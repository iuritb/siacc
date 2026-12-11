package br.gov.caixa.siacc.pix.resource;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.inOrder;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.jboss.resteasy.reactive.multipart.FileUpload;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.io.TempDir;
import org.mockito.InOrder;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import br.gov.caixa.siacc.pix.batch.GeradorRemessaBatch;
import br.gov.caixa.siacc.pix.dto.ArquivoRemessaDTO;
import br.gov.caixa.siacc.pix.dto.RecordDTO;
import br.gov.caixa.siacc.pix.dto.ValidateItemRemessaDTO;
import br.gov.caixa.siacc.pix.dto.ValidateItemRemessaExceptionDTO;
import br.gov.caixa.siacc.pix.enums.EnumSituacaoValidacao;
import br.gov.caixa.siacc.pix.service.ArquivoService;
import br.gov.caixa.siacc.pix.service.BeanService;
import br.gov.caixa.siacc.pix.service.GeradorRemessaService;
import br.gov.caixa.siacc.pix.suporte.client.dto.ResponsavelDTO;
import br.gov.caixa.siacc.pix.suporte.client.dto.ResponseDTO;
import br.gov.caixa.siacc.pix.suporte.db.entity.ItemRemessa;
import br.gov.caixa.siacc.pix.suporte.db.entity.Remessa;
import br.gov.caixa.siacc.pix.suporte.db.entity.TipoArquivoRemessa;
import br.gov.caixa.siacc.pix.suporte.db.enums.EnumSituacaoItemRemessa;
import br.gov.caixa.siacc.pix.suporte.enums.Environment;
import br.gov.caixa.siacc.pix.suporte.security.TokenClient;
import br.gov.caixa.siacc.pix.suporte.util.SystemProperties;
import br.gov.caixa.siacc.pix.utils.VerificadorDeAmbiente;
import jakarta.ws.rs.core.Response;

@ExtendWith(MockitoExtension.class)
class GeradorRemessaResourceTest {

    private static final String ACC_MATRIZ = "ACC_MATRIZ";
    private static final String ACC_GESTOR = "ACC_GESTOR";
    private static final String ACC_ADMIN = "ACC_ADMIN";
    private static final String SEM_PERFIL = "SEM_PERFIL";

    private static final String FORBIDDEN_MESSAGE =
            "O usuário não possui o perfil necessário para uso deste recurso";

    private static final String FILE_NOT_FOUND =
            "O arquivo solicitado não foi localizado";

    public static final String RESULTADO_TXT = "resultado.txt";
    public static final String SCRIPT_TXT = "script.txt";
    public static final String CONTROLE_TXT = "controle.txt";
    public static final String RETORNO_TXT = "retorno.txt";
    public static final String REMESSA_TXT = "remessa.txt";
    public static final String PROCESSADO_REMESSA_TXT = "PROCESSADO_remessa.txt";
    public static final String CONTEUDO = "conteudo";
    public static final String UPLOAD_TXT = "upload.txt";
    public static final String REMESSA_750_TXT = "remessa750.txt";
    public static final String REMESSA_150_TXT = "remessa150.txt";
    public static final String DETALHE = "Detalhe";
    public static final String AGENCIA = "agencia";
    public static final String AGENCIA_INVALIDA = "Agência inválida";
    
    private static final String MANUAL750 = "manual750";
	private static final String O_ARQUIVO_SELECIONADO_JA_EXISTE = "O arquivo selecionado já existe";
	private static final String ARQUIVO_DE_REMESSA_RECEBIDO_COM_SUCESSO = "Arquivo de remessa recebido com sucesso";
	private static final String NAO_FOI_POSSIVEL_CARREGAR_O_ARQUIVO_SELECIONADO = "Não foi possivel carregar o arquivo selecionado";
    

    @Mock
    private TokenClient tokenClient;

    @Mock
    private BeanService beanService;

    @Mock
    private GeradorRemessaBatch geradorRemessaBatch;

    @Mock
    private VerificadorDeAmbiente verificadorDeAmbiente;

    @Mock
    private GeradorRemessaService geradorRemessaService;

    @Mock
    private SystemProperties systemProperties;

    @Mock
    private ArquivoService arquivoService;

    @InjectMocks
    private GeradorRemessaResource resource;

    @TempDir
    Path tempDir;

    /*
     * Esses atributos somente serão usados nos testes de upload
     * que precisam acessar TipoArquivoRemessa.CNAB_750.getId().
     */
    private TipoArquivoRemessa tipoCnab750Original;
    private boolean tipoCnab750Substituido;

    @BeforeEach
    void configurarTeste() {
        /*
         * Não coloque nenhum when(...) neste método.
         *
         * Todo stubbing realizado em @BeforeEach precisa ser consumido
         * por todos os testes, caso contrário o Mockito lança
         * UnnecessaryStubbingException.
         */
        resource.arquivoProcessado = "PROCESSADO_";
        resource.filePattern = "^REMESSA_.*\\.TXT$";
        resource.friendlyPattern = "REMESSA_*.TXT";
        resource.hubPattern = "HUB";

        tipoCnab750Original = TipoArquivoRemessa.CNAB_750;
        tipoCnab750Substituido = false;
    }

    @AfterEach
    void restaurarTipoCnab750() throws Exception {
        if (tipoCnab750Substituido) {
            definirTipoCnab750(tipoCnab750Original);
            tipoCnab750Substituido = false;
        }
    }

    @Nested
    class GeradorBatchSwitchTest {

        @Test
        void deveAtivarBatch() {
            Response response = resource.geradorBatchSwitch("ATIVAR");

            assertEquals(Response.Status.OK.getStatusCode(), response.getStatus());
            assertInstanceOf(ResponseDTO.class, response.getEntity());

            verify(verificadorDeAmbiente).validarAmbiente();
            verify(geradorRemessaBatch).setAgendamentoEnabled(true);
            verify(geradorRemessaBatch, never())
                    .setAgendamentoEnabled(false);
        }

        @Test
        void deveDesativarBatch() {
            Response response = resource.geradorBatchSwitch("DESATIVAR");

            assertEquals(Response.Status.OK.getStatusCode(), response.getStatus());
            assertInstanceOf(ResponseDTO.class, response.getEntity());

            verify(verificadorDeAmbiente).validarAmbiente();
            verify(geradorRemessaBatch).setAgendamentoEnabled(false);
            verify(geradorRemessaBatch, never())
                    .setAgendamentoEnabled(true);
        }

        @Test
        void deveIgnorarMaiusculasEMinusculasNoStatus() {
            Response response = resource.geradorBatchSwitch("ativar");

            assertEquals(Response.Status.OK.getStatusCode(), response.getStatus());
            verify(geradorRemessaBatch).setAgendamentoEnabled(true);
        }

        @Test
        void deveRetornarBadRequestParaStatusInvalido() {
            Response response = resource.geradorBatchSwitch("PAUSAR");

            assertEquals(
                    Response.Status.BAD_REQUEST.getStatusCode(),
                    response.getStatus()
            );
            assertEquals(
                    "o valor informado não é válido",
                    response.getEntity()
            );

            verify(verificadorDeAmbiente).validarAmbiente();
            verifyNoInteractions(geradorRemessaBatch);
        }
    }

    @Nested
    class ExecutarRemessaTest {

        @Test
        void deveExecutarRemessaParaUsuarioMatriz() {
            configurarUsuarioComPerfis(ACC_MATRIZ);

            Response response = resource.executarRemessa();

            assertEquals(Response.Status.OK.getStatusCode(), response.getStatus());
            assertEquals(
                    "Processamento de remessa concluido",
                    response.getEntity()
            );

            verify(geradorRemessaBatch).geradorRemessas();
        }

        @Test
        void deveExecutarRemessaParaUsuarioGestor() {
            configurarUsuarioComPerfis(ACC_GESTOR);

            Response response = resource.executarRemessa();

            assertEquals(Response.Status.OK.getStatusCode(), response.getStatus());
            verify(geradorRemessaBatch).geradorRemessas();
        }

        @Test
        void deveExecutarRemessaParaAdminNoAmbienteDes() {
            configurarUsuarioComPerfis(ACC_ADMIN);

            when(systemProperties.getApplicationEnvironment())
                    .thenReturn(Environment.DES);

            Response response = resource.executarRemessa();

            assertEquals(Response.Status.OK.getStatusCode(), response.getStatus());
            verify(geradorRemessaBatch).geradorRemessas();
        }

        @Test
        void deveRetornarForbiddenParaUsuarioSemPerfilNoAmbienteDes() {
            configurarUsuarioComPerfis(SEM_PERFIL);

            when(systemProperties.getApplicationEnvironment())
                    .thenReturn(Environment.DES);

            Response response = resource.executarRemessa();

            assertForbidden(response);
            verify(geradorRemessaBatch, never()).geradorRemessas();
        }
    }

    @Nested
    class DownloadResultadoScriptTest {

        @Test
        void deveRetornarForbiddenSemPerfil() {
            configurarUsuarioComPerfis(SEM_PERFIL);

            Response response =
                    resource.downloadRemessaResultadoScript(RESULTADO_TXT);

            assertForbidden(response);
            verifyNoInteractions(arquivoService);
        }

        @Test
        void deveRetornarBadRequestQuandoArquivoForNull() {
            configurarUsuarioComPerfis(ACC_MATRIZ);

            when(arquivoService.verificaArquivoCopiado(RESULTADO_TXT))
                    .thenReturn(null);

            Response response =
                    resource.downloadRemessaResultadoScript(RESULTADO_TXT);

            assertArquivoNaoEncontrado(response);

            verify(arquivoService).verificaCaminhoCopiado();
            verify(arquivoService).verificaArquivoCopiado(RESULTADO_TXT);
        }

        @Test
        void deveRetornarBadRequestQuandoArquivoNaoExistir() {
            configurarUsuarioComPerfis(ACC_MATRIZ);

            File arquivoInexistente =
                    tempDir.resolve("resultado-inexistente.txt").toFile();

            when(arquivoService.verificaArquivoCopiado(RESULTADO_TXT))
                    .thenReturn(arquivoInexistente);

            Response response =
                    resource.downloadRemessaResultadoScript(RESULTADO_TXT);

            assertArquivoNaoEncontrado(response);
        }

        @Test
        void deveBaixarResultadoDoScript() throws Exception {
            configurarUsuarioComPerfis(ACC_GESTOR);

            File arquivo = Files.createFile(
                    tempDir.resolve(RESULTADO_TXT)
            ).toFile();

            when(arquivoService.verificaArquivoCopiado(RESULTADO_TXT))
                    .thenReturn(arquivo);

            Response response =
                    resource.downloadRemessaResultadoScript(RESULTADO_TXT);

            assertDownload(response, arquivo, RESULTADO_TXT);
            verify(arquivoService).verificaCaminhoCopiado();
        }
    }

    @Nested
    class DownloadScriptTest {

        @Test
        void deveRetornarForbiddenSemPerfil() {
            configurarUsuarioComPerfis(SEM_PERFIL);

            Response response =
                    resource.downloadRemessaScript(SCRIPT_TXT);

            assertForbidden(response);
            verifyNoInteractions(arquivoService);
        }

        @Test
        void deveRetornarBadRequestQuandoArquivoForNull() {
            configurarUsuarioComPerfis(ACC_MATRIZ);

            when(arquivoService.verificaArquivoRetorno(SCRIPT_TXT))
                    .thenReturn(null);

            Response response =
                    resource.downloadRemessaScript(SCRIPT_TXT);

            assertArquivoNaoEncontrado(response);
            verify(arquivoService).verificaCaminhoRetorno();
        }

        @Test
        void deveBaixarScript() throws Exception {
            configurarUsuarioComPerfis(ACC_MATRIZ);

            File arquivo = Files.createFile(
                    tempDir.resolve(SCRIPT_TXT)
            ).toFile();

            when(arquivoService.verificaArquivoRetorno(SCRIPT_TXT))
                    .thenReturn(arquivo);

            Response response =
                    resource.downloadRemessaScript(SCRIPT_TXT);

            assertDownload(response, arquivo, SCRIPT_TXT);
            verify(arquivoService).verificaCaminhoRetorno();
        }
    }

    @Nested
    class DownloadControleTest {

        @Test
        void deveRetornarForbiddenSemPerfil() {
            configurarUsuarioComPerfis(SEM_PERFIL);

            Response response =
                    resource.downloadRemessaControle(CONTROLE_TXT);

            assertForbidden(response);
            verifyNoInteractions(arquivoService);
        }

        @Test
        void deveRetornarBadRequestQuandoControleForNull() {
            configurarUsuarioComPerfis(ACC_MATRIZ);

            when(arquivoService.verificaArquivoRetorno(CONTROLE_TXT))
                    .thenReturn(null);

            Response response =
                    resource.downloadRemessaControle(CONTROLE_TXT);

            assertArquivoNaoEncontrado(response);
        }

        @Test
        void deveBaixarControle() throws Exception {
            configurarUsuarioComPerfis(ACC_GESTOR);

            File arquivo = Files.createFile(
                    tempDir.resolve(CONTROLE_TXT)
            ).toFile();

            when(arquivoService.verificaArquivoRetorno(CONTROLE_TXT))
                    .thenReturn(arquivo);

            Response response =
                    resource.downloadRemessaControle(CONTROLE_TXT);

            assertDownload(response, arquivo, CONTROLE_TXT);
            verify(arquivoService).verificaCaminhoRetorno();
        }
    }

    @Nested
    class DownloadRetornoTest {

        @Test
        void deveRetornarForbiddenSemPerfil() {
            configurarUsuarioComPerfis(SEM_PERFIL);

            Response response =
                    resource.downloadRemessaRetorno(RETORNO_TXT);

            assertForbidden(response);
            verifyNoInteractions(arquivoService);
        }

        @Test
        void deveRetornarBadRequestQuandoRetornoForNull() {
            configurarUsuarioComPerfis(ACC_MATRIZ);

            when(arquivoService.verificaArquivoRetorno(RETORNO_TXT))
                    .thenReturn(null);

            Response response =
                    resource.downloadRemessaRetorno(RETORNO_TXT);

            assertArquivoNaoEncontrado(response);
        }

        @Test
        void deveBaixarRetorno() throws Exception {
            configurarUsuarioComPerfis(ACC_MATRIZ);

            File arquivo = Files.createFile(
                    tempDir.resolve(RETORNO_TXT)
            ).toFile();

            when(arquivoService.verificaArquivoRetorno(RETORNO_TXT))
                    .thenReturn(arquivo);

            Response response =
                    resource.downloadRemessaRetorno(RETORNO_TXT);

            assertDownload(response, arquivo, RETORNO_TXT);
            verify(arquivoService).verificaCaminhoRetorno();
        }
    }

    @Nested
    class DownloadRemessaTest {

        @Test
        void deveRetornarForbiddenSemPerfil() {
            configurarUsuarioComPerfis(SEM_PERFIL);

            Response response = resource.downloadRemessa(REMESSA_TXT);

            assertForbidden(response);
            verifyNoInteractions(arquivoService);
        }

        @Test
        void deveBaixarArquivoOriginal() throws Exception {
            configurarUsuarioComPerfis(ACC_MATRIZ);

            File arquivo = Files.createFile(
                    tempDir.resolve(REMESSA_TXT)
            ).toFile();

            when(arquivoService.verificaArquivoRemessa(REMESSA_TXT))
                    .thenReturn(arquivo);

            Response response = resource.downloadRemessa(REMESSA_TXT);

            assertDownload(response, arquivo, REMESSA_TXT);

            verify(arquivoService).verificaCaminhoRemessa();
            verify(arquivoService).verificaArquivoRemessa(REMESSA_TXT);
            verify(arquivoService, never())
                    .verificaArquivoRemessa(PROCESSADO_REMESSA_TXT);
        }

        @Test
        void deveBaixarProcessadoQuandoOriginalForNull()
                throws Exception {

            configurarUsuarioComPerfis(ACC_GESTOR);

            File processado = Files.createFile(
                    tempDir.resolve(PROCESSADO_REMESSA_TXT)
            ).toFile();

            when(arquivoService.verificaArquivoRemessa(REMESSA_TXT))
                    .thenReturn(null);

            when(arquivoService.verificaArquivoRemessa(
                    PROCESSADO_REMESSA_TXT
            )).thenReturn(processado);

            Response response = resource.downloadRemessa(REMESSA_TXT);

            assertDownload(response, processado, REMESSA_TXT);
        }

        @Test
        void deveBaixarProcessadoQuandoOriginalNaoExistir()
                throws Exception {

            configurarUsuarioComPerfis(ACC_GESTOR);

            File originalInexistente =
                    tempDir.resolve("original-inexistente.txt").toFile();

            File processado = Files.createFile(
                    tempDir.resolve(PROCESSADO_REMESSA_TXT)
            ).toFile();

            when(arquivoService.verificaArquivoRemessa(REMESSA_TXT))
                    .thenReturn(originalInexistente);

            when(arquivoService.verificaArquivoRemessa(
                    PROCESSADO_REMESSA_TXT
            )).thenReturn(processado);

            Response response = resource.downloadRemessa(REMESSA_TXT);

            assertDownload(response, processado, REMESSA_TXT);
        }

        @Test
        void deveRetornarBadRequestQuandoAmbosForemNull() {
            configurarUsuarioComPerfis(ACC_MATRIZ);

            when(arquivoService.verificaArquivoRemessa(REMESSA_TXT))
                    .thenReturn(null);

            when(arquivoService.verificaArquivoRemessa(
                    PROCESSADO_REMESSA_TXT
            )).thenReturn(null);

            Response response = resource.downloadRemessa(REMESSA_TXT);

            assertArquivoNaoEncontrado(response);
        }
    }

    @Nested
    class EnviarRemessaTest {

		@Test
        void deveRetornarForbiddenSemPerfil() {
            configurarUsuarioComPerfis(SEM_PERFIL);

            ArquivoRemessaDTO dto = mock(ArquivoRemessaDTO.class);

            Response response = resource.enviarRemessa(dto);

            assertForbidden(response);

            verify(dto, never()).getConteudo();
            verifyNoInteractions(arquivoService);
            verifyNoInteractions(geradorRemessaService);
        }

        @Test
        void deveRetornarBadRequestQuandoFalharLeituraDoUpload() {
            configurarUsuarioComPerfis(ACC_MATRIZ);

            ArquivoRemessaDTO dto = mock(ArquivoRemessaDTO.class);
            FileUpload upload = mock(FileUpload.class);

            when(dto.getConteudo()).thenReturn(upload);
            when(upload.filePath()).thenReturn(
                    tempDir.resolve("arquivo-inexistente.txt")
            );

            Response response = resource.enviarRemessa(dto);

            assertEquals(
                    Response.Status.BAD_REQUEST.getStatusCode(),
                    response.getStatus()
            );
            assertEquals(
                    NAO_FOI_POSSIVEL_CARREGAR_O_ARQUIVO_SELECIONADO,
                    response.getEntity()
            );

            verifyNoInteractions(geradorRemessaService);
        }

        @Test
        void deveRetornarBadRequestParaFormatoNaoReconhecido()
                throws Exception {

            configurarUsuarioComPerfis(ACC_MATRIZ);

            Path upload = criarArquivo(UPLOAD_TXT, CONTEUDO);
            ArquivoRemessaDTO dto =
                    criarMockUpload(upload, UPLOAD_TXT);

            when(geradorRemessaService.identificarTipoArquivoRemessa(
                    any(byte[].class),
                    eq(UPLOAD_TXT)
            )).thenReturn(null);

            Response response = resource.enviarRemessa(dto);

            assertEquals(
                    Response.Status.BAD_REQUEST.getStatusCode(),
                    response.getStatus()
            );
            assertEquals(
                    "Formato do arquivo selecionado não reconhecido",
                    response.getEntity()
            );

            verify(arquivoService).verificaCaminhoRemessa();
        }

        @Test
        void deveEnviarArquivoCnab750() throws Exception {
            configurarUsuarioComPerfis(ACC_MATRIZ);

            TipoArquivoRemessa tipo750 =
                    configurarTipoCnab750(750);

            byte[] conteudo =
                    "conteudo 750".getBytes(StandardCharsets.UTF_8);

            Path upload = tempDir.resolve("upload750.txt");
            Files.write(upload, conteudo);

            Path destino = Files.createDirectory(
                    tempDir.resolve(MANUAL750)
            );

            ArquivoRemessaDTO dto =
                    criarMockUpload(upload, REMESSA_750_TXT);

            when(geradorRemessaService.identificarTipoArquivoRemessa(
                    any(byte[].class),
                    eq(REMESSA_750_TXT)
            )).thenReturn(tipo750);

            when(arquivoService.getCaminhoRemessaManual750())
                    .thenReturn(destino.toString());

            Response response = resource.enviarRemessa(dto);

            assertEquals(Response.Status.OK.getStatusCode(), response.getStatus());
            assertEquals(
                    ARQUIVO_DE_REMESSA_RECEBIDO_COM_SUCESSO,
                    response.getEntity()
            );

            Path gravado = destino.resolve(REMESSA_750_TXT);

            assertTrue(Files.exists(gravado));
            assertArrayEquals(conteudo, Files.readAllBytes(gravado));

            verify(arquivoService).getCaminhoRemessaManual750();
            verify(arquivoService, never())
                    .getCaminhoRemessaManual150();
        }

        @Test
        void deveEnviarTipoNao750ParaDiretorio150()
                throws Exception {

            configurarUsuarioComPerfis(ACC_GESTOR);

            /*
             * O tipo estático retorna 750.
             * O tipo identificado retorna 150.
             */
            configurarTipoCnab750(750);

            TipoArquivoRemessa tipo150 =
                    mock(TipoArquivoRemessa.class);

            /*
             * getId() retorna Integer.
             * Não acesse outro mock dentro do thenReturn.
             */
            Integer id150 = Integer.valueOf(150);

            when(tipo150.getId()).thenReturn(id150);

            Path upload = criarArquivo(
                    "upload150.txt",
                    "conteudo 150"
            );

            Path destino = Files.createDirectory(
                    tempDir.resolve("manual150")
            );

            ArquivoRemessaDTO dto =
                    criarMockUpload(upload, REMESSA_150_TXT);

            when(geradorRemessaService.identificarTipoArquivoRemessa(
                    any(byte[].class),
                    eq(REMESSA_150_TXT)
            )).thenReturn(tipo150);

            when(arquivoService.getCaminhoRemessaManual150())
                    .thenReturn(destino.toString());

            Response response = resource.enviarRemessa(dto);

            assertEquals(Response.Status.OK.getStatusCode(), response.getStatus());
            assertEquals(
                    ARQUIVO_DE_REMESSA_RECEBIDO_COM_SUCESSO,
                    response.getEntity()
            );

            assertTrue(
                    Files.exists(destino.resolve(REMESSA_150_TXT))
            );

            verify(arquivoService).getCaminhoRemessaManual150();
            verify(arquivoService, never())
                    .getCaminhoRemessaManual750();
        }

        @Test
        void deveRecusarArquivoOriginalDuplicado()
                throws Exception {

            configurarUsuarioComPerfis(ACC_MATRIZ);

            TipoArquivoRemessa tipo750 =
                    configurarTipoCnab750(750);

            Path upload = criarArquivo(
                    "upload-original.txt",
                    CONTEUDO
            );

            Path destino = Files.createDirectory(
                    tempDir.resolve("duplicado-original")
            );

            Files.createFile(destino.resolve(REMESSA_TXT));

            ArquivoRemessaDTO dto =
                    criarMockUpload(upload, REMESSA_TXT);

            when(geradorRemessaService.identificarTipoArquivoRemessa(
                    any(byte[].class),
                    eq(REMESSA_TXT)
            )).thenReturn(tipo750);

            when(arquivoService.getCaminhoRemessaManual750())
                    .thenReturn(destino.toString());

            Response response = resource.enviarRemessa(dto);

            assertEquals(
                    Response.Status.BAD_REQUEST.getStatusCode(),
                    response.getStatus()
            );
            assertEquals(
                    O_ARQUIVO_SELECIONADO_JA_EXISTE,
                    response.getEntity()
            );
        }

        @Test
        void deveRecusarArquivoProcessadoDuplicado()
                throws Exception {

            configurarUsuarioComPerfis(ACC_MATRIZ);

            TipoArquivoRemessa tipo750 =
                    configurarTipoCnab750(750);

            Path upload = criarArquivo(
                    "upload-processado.txt",
                    CONTEUDO
            );

            Path destino = Files.createDirectory(
                    tempDir.resolve("duplicado-processado")
            );

            Path processado =
                    destino.resolve(PROCESSADO_REMESSA_TXT);

            Files.createFile(processado);

            ArquivoRemessaDTO dto =
                    criarMockUpload(upload, REMESSA_TXT);

            when(geradorRemessaService.identificarTipoArquivoRemessa(
                    any(byte[].class),
                    eq(REMESSA_TXT)
            )).thenReturn(tipo750);

            when(arquivoService.getCaminhoRemessaManual750())
                    .thenReturn(destino.toString());

            Response response = resource.enviarRemessa(dto);

            assertEquals(
                    Response.Status.BAD_REQUEST.getStatusCode(),
                    response.getStatus()
            );
            assertEquals(
                    O_ARQUIVO_SELECIONADO_JA_EXISTE,
                    response.getEntity()
            );

            assertFalse(Files.exists(destino.resolve(REMESSA_TXT)));
            assertTrue(Files.exists(processado));
        }

        @Test
        void deveRetornarBadRequestQuandoFalharGravacao()
                throws Exception {

            configurarUsuarioComPerfis(ACC_MATRIZ);

            TipoArquivoRemessa tipo750 =
                    configurarTipoCnab750(750);

            Path upload = criarArquivo(
                    "upload-falha.txt",
                    CONTEUDO
            );

            Path destinoInexistente = tempDir
                    .resolve("diretorio-pai-inexistente")
                    .resolve(MANUAL750);

            ArquivoRemessaDTO dto =
                    criarMockUpload(upload, REMESSA_TXT);

            when(geradorRemessaService.identificarTipoArquivoRemessa(
                    any(byte[].class),
                    eq(REMESSA_TXT)
            )).thenReturn(tipo750);

            when(arquivoService.getCaminhoRemessaManual750())
                    .thenReturn(destinoInexistente.toString());

            Response response = resource.enviarRemessa(dto);

            assertEquals(
                    Response.Status.BAD_REQUEST.getStatusCode(),
                    response.getStatus()
            );
            assertEquals(
                    "Falha ao gravar o arquivo",
                    response.getEntity()
            );

            assertFalse(
                    Files.exists(
                            destinoInexistente.resolve(REMESSA_TXT)
                    )
            );
        }
    }

    
    @Nested
    class EnviarRemessaAutomaticoTest {

        @Test
        void deveRetornarForbiddenSemPerfil() {
            configurarUsuarioComPerfis(SEM_PERFIL);

            ArquivoRemessaDTO dto = mock(ArquivoRemessaDTO.class);

            Response response = resource.enviarRemessaAutomatico(dto);

            assertForbidden(response);

            verify(dto, never()).getConteudo();
            verifyNoInteractions(arquivoService);
            verifyNoInteractions(geradorRemessaService);
        }

        @Test
        void deveRetornarBadRequestQuandoFalharLeituraDoUpload() {
            configurarUsuarioComPerfis(ACC_MATRIZ);

            ArquivoRemessaDTO dto = mock(ArquivoRemessaDTO.class);
            FileUpload upload = mock(FileUpload.class);

            when(dto.getConteudo()).thenReturn(upload);
            when(upload.filePath()).thenReturn(
                    tempDir.resolve("arquivo-inexistente.txt")
            );

            Response response = resource.enviarRemessaAutomatico(dto);

            assertEquals(
                    Response.Status.BAD_REQUEST.getStatusCode(),
                    response.getStatus()
            );
            assertEquals(
            		NAO_FOI_POSSIVEL_CARREGAR_O_ARQUIVO_SELECIONADO,
                    response.getEntity()
            );

            verifyNoInteractions(geradorRemessaService);
        }

        @Test
        void deveRetornarBadRequestParaFormatoNaoReconhecido()
                throws Exception {

            configurarUsuarioComPerfis(ACC_MATRIZ);

            Path upload = criarArquivo(UPLOAD_TXT, CONTEUDO);
            ArquivoRemessaDTO dto =
                    criarMockUpload(upload, UPLOAD_TXT);

            when(geradorRemessaService.identificarTipoArquivoRemessa(
                    any(byte[].class),
                    eq(UPLOAD_TXT)
            )).thenReturn(null);

            Response response = resource.enviarRemessaAutomatico(dto);

            assertEquals(
                    Response.Status.BAD_REQUEST.getStatusCode(),
                    response.getStatus()
            );
            assertEquals(
                    "Formato do arquivo selecionado não reconhecido",
                    response.getEntity()
            );

            verify(arquivoService).verificaCaminhoRemessa();
        }

        @Test
        void deveEnviarArquivoCnab750() throws Exception {
            configurarUsuarioComPerfis(ACC_MATRIZ);

            TipoArquivoRemessa tipo750 =
                    configurarTipoCnab750(750);

            byte[] conteudo =
                    "conteudo 750".getBytes(StandardCharsets.UTF_8);

            Path upload = tempDir.resolve("upload750.txt");
            Files.write(upload, conteudo);

            Path destino = Files.createDirectory(
                    tempDir.resolve(MANUAL750)
            );

            ArquivoRemessaDTO dto =
                    criarMockUpload(upload, REMESSA_750_TXT);

            when(geradorRemessaService.identificarTipoArquivoRemessa(
                    any(byte[].class),
                    eq(REMESSA_750_TXT)
            )).thenReturn(tipo750);

            when(arquivoService.getCaminhoRemessa750())
                    .thenReturn(destino.toString());

            Response response = resource.enviarRemessaAutomatico(dto);

            assertEquals(Response.Status.OK.getStatusCode(), response.getStatus());
            assertEquals(
            		ARQUIVO_DE_REMESSA_RECEBIDO_COM_SUCESSO,
                    response.getEntity()
            );

            Path gravado = destino.resolve(REMESSA_750_TXT);

            assertTrue(Files.exists(gravado));
            assertArrayEquals(conteudo, Files.readAllBytes(gravado));

            verify(arquivoService).getCaminhoRemessa750();
            verify(arquivoService, never())
                    .getCaminhoRemessa150();
        }

        @Test
        void deveEnviarTipoNao750ParaDiretorio150()
                throws Exception {

            configurarUsuarioComPerfis(ACC_GESTOR);

            /*
             * O tipo estático retorna 750.
             * O tipo identificado retorna 150.
             */
            configurarTipoCnab750(750);

            TipoArquivoRemessa tipo150 =
                    mock(TipoArquivoRemessa.class);

            /*
             * getId() retorna Integer.
             * Não acesse outro mock dentro do thenReturn.
             */
            Integer id150 = Integer.valueOf(150);

            when(tipo150.getId()).thenReturn(id150);

            Path upload = criarArquivo(
                    "upload150.txt",
                    "conteudo 150"
            );

            Path destino = Files.createDirectory(
                    tempDir.resolve("manual150")
            );

            ArquivoRemessaDTO dto =
                    criarMockUpload(upload, REMESSA_150_TXT);

            when(geradorRemessaService.identificarTipoArquivoRemessa(
                    any(byte[].class),
                    eq(REMESSA_150_TXT)
            )).thenReturn(tipo150);

            when(arquivoService.getCaminhoRemessa150())
                    .thenReturn(destino.toString());

            Response response = resource.enviarRemessaAutomatico(dto);

            assertEquals(Response.Status.OK.getStatusCode(), response.getStatus());
            assertEquals(
            		ARQUIVO_DE_REMESSA_RECEBIDO_COM_SUCESSO,
                    response.getEntity()
            );

            assertTrue(
                    Files.exists(destino.resolve(REMESSA_150_TXT))
            );

            verify(arquivoService).getCaminhoRemessa150();
            verify(arquivoService, never())
                    .getCaminhoRemessa750();
        }

        @Test
        void deveRecusarArquivoOriginalDuplicado()
                throws Exception {

            configurarUsuarioComPerfis(ACC_MATRIZ);

            TipoArquivoRemessa tipo750 =
                    configurarTipoCnab750(750);

            Path upload = criarArquivo(
                    "upload-original.txt",
                    CONTEUDO
            );

            Path destino = Files.createDirectory(
                    tempDir.resolve("duplicado-original")
            );

            Files.createFile(destino.resolve(REMESSA_TXT));

            ArquivoRemessaDTO dto =
                    criarMockUpload(upload, REMESSA_TXT);

            when(geradorRemessaService.identificarTipoArquivoRemessa(
                    any(byte[].class),
                    eq(REMESSA_TXT)
            )).thenReturn(tipo750);

            when(arquivoService.getCaminhoRemessa750())
                    .thenReturn(destino.toString());

            Response response = resource.enviarRemessaAutomatico(dto);

            assertEquals(
                    Response.Status.BAD_REQUEST.getStatusCode(),
                    response.getStatus()
            );
            assertEquals(
            		O_ARQUIVO_SELECIONADO_JA_EXISTE,
                    response.getEntity()
            );
        }

        @Test
        void deveRecusarArquivoProcessadoDuplicado()
                throws Exception {

            configurarUsuarioComPerfis(ACC_MATRIZ);

            TipoArquivoRemessa tipo750 =
                    configurarTipoCnab750(750);

            Path upload = criarArquivo(
                    "upload-processado.txt",
                    CONTEUDO
            );

            Path destino = Files.createDirectory(
                    tempDir.resolve("duplicado-processado")
            );

            Path processado =
                    destino.resolve(PROCESSADO_REMESSA_TXT);

            Files.createFile(processado);

            ArquivoRemessaDTO dto =
                    criarMockUpload(upload, REMESSA_TXT);

            when(geradorRemessaService.identificarTipoArquivoRemessa(
                    any(byte[].class),
                    eq(REMESSA_TXT)
            )).thenReturn(tipo750);

            when(arquivoService.getCaminhoRemessa750())
                    .thenReturn(destino.toString());

            Response response = resource.enviarRemessaAutomatico(dto);

            assertEquals(
                    Response.Status.BAD_REQUEST.getStatusCode(),
                    response.getStatus()
            );
            assertEquals(
            		O_ARQUIVO_SELECIONADO_JA_EXISTE,
                    response.getEntity()
            );

            assertFalse(Files.exists(destino.resolve(REMESSA_TXT)));
            assertTrue(Files.exists(processado));
        }

        @Test
        void deveRetornarBadRequestQuandoFalharGravacao()
                throws Exception {

            configurarUsuarioComPerfis(ACC_MATRIZ);

            TipoArquivoRemessa tipo750 =
                    configurarTipoCnab750(750);

            Path upload = criarArquivo(
                    "upload-falha.txt",
                    CONTEUDO
            );

            Path destinoInexistente = tempDir
                    .resolve("diretorio-pai-inexistente")
                    .resolve(MANUAL750);

            ArquivoRemessaDTO dto =
                    criarMockUpload(upload, REMESSA_TXT);

            when(geradorRemessaService.identificarTipoArquivoRemessa(
                    any(byte[].class),
                    eq(REMESSA_TXT)
            )).thenReturn(tipo750);

            when(arquivoService.getCaminhoRemessa750())
                    .thenReturn(destinoInexistente.toString());

            Response response = resource.enviarRemessaAutomatico(dto);

            assertEquals(
                    Response.Status.BAD_REQUEST.getStatusCode(),
                    response.getStatus()
            );
            assertEquals(
                    "Falha ao gravar o arquivo",
                    response.getEntity()
            );

            assertFalse(
                    Files.exists(
                            destinoInexistente.resolve(REMESSA_TXT)
                    )
            );
        }
    }

    
    @Nested
    class ValidarRemessaTest {

        @Test
        void deveRetornarBadRequestParaNomeForaDoPadrao() {
            ArquivoRemessaDTO dto = mock(ArquivoRemessaDTO.class);
            FileUpload upload = mock(FileUpload.class);

            when(dto.getConteudo()).thenReturn(upload);
            when(upload.fileName()).thenReturn("arquivo.csv");

            Response response = resource.validarRemessa(dto);

            assertEquals(
                    Response.Status.BAD_REQUEST.getStatusCode(),
                    response.getStatus()
            );
            assertEquals(
                    "O arquivo selecionado esta fora do padrão "
                            + "pré-definido: REMESSA_*.TXT",
                    response.getEntity()
            );

            verifyNoInteractions(tokenClient);
            verifyNoInteractions(geradorRemessaService);
        }

        @Test
        void deveRetornarBadRequestQuandoFalharLeitura() {
            ArquivoRemessaDTO dto = mock(ArquivoRemessaDTO.class);
            FileUpload upload = mock(FileUpload.class);

            /*
             * validarRemessa obtém o usuário, mas não lê os perfis.
             * Portanto, não use configurarUsuarioComPerfis neste teste.
             */
            configurarUsuarioSemPerfis();

            when(dto.getConteudo()).thenReturn(upload);
            when(upload.fileName()).thenReturn("REMESSA_TESTE.TXT");
            when(upload.filePath()).thenReturn(
                    tempDir.resolve("inexistente.txt")
            );

            Response response = resource.validarRemessa(dto);

            assertEquals(
                    Response.Status.BAD_REQUEST.getStatusCode(),
                    response.getStatus()
            );
            assertEquals(
            		NAO_FOI_POSSIVEL_CARREGAR_O_ARQUIVO_SELECIONADO,
                    response.getEntity()
            );

            verify(tokenClient).usuario();
            verify(upload).filePath();
            verifyNoInteractions(geradorRemessaService);
            verifyNoInteractions(beanService);
        }
    }

    @Nested
    class ProcessaRegistrosTest {

        @Test
        void deveManterArquivoValidoSemErroOuInconsistencia() {
            ItemRemessa item = mock(ItemRemessa.class);
            RecordDTO record = mock(RecordDTO.class);

            when(item.getSituacao()).thenReturn(null);
            when(item.getNome()).thenReturn(DETALHE);
            when(item.getTipo()).thenReturn(null);

            when(record.getItemRemessa()).thenReturn(item);
            when(record.getNumeroRegistro()).thenReturn(1);
            when(record.getExceptionList())
                    .thenReturn(Collections.emptyMap());

            List<ValidateItemRemessaDTO> itens = new ArrayList<>();

            boolean resultado = resource.processaRegistros(
                    List.of(record),
                    true,
                    itens
            );

            assertTrue(resultado);
            assertEquals(1, itens.size());
            assertEquals(
                    EnumSituacaoValidacao.VALIDO,
                    itens.get(0).getSituacao()
            );
        }

        @Test
        void deveInvalidarArquivoQuandoItemPossuirErro() {
            ItemRemessa item = mock(ItemRemessa.class);
            RecordDTO record = mock(RecordDTO.class);

            when(item.getSituacao())
                    .thenReturn(EnumSituacaoItemRemessa.ERRO);
            when(item.getNome()).thenReturn(DETALHE);
            when(item.getTipo()).thenReturn(null);

            when(record.getItemRemessa()).thenReturn(item);
            when(record.getNumeroRegistro()).thenReturn(2);
            when(record.getExceptionList()).thenReturn(null);

            List<ValidateItemRemessaDTO> itens = new ArrayList<>();

            boolean resultado = resource.processaRegistros(
                    List.of(record),
                    true,
                    itens
            );

            assertFalse(resultado);
            assertEquals(
                    EnumSituacaoValidacao.INVALIDO,
                    itens.get(0).getSituacao()
            );
            assertNull(itens.get(0).getInconsistencias());
        }

        @Test
        void deveInvalidarArquivoQuandoItemForInvalido() {
            ItemRemessa item = mock(ItemRemessa.class);
            RecordDTO record = mock(RecordDTO.class);

            when(item.getSituacao())
                    .thenReturn(EnumSituacaoItemRemessa.INVALIDO);
            when(item.getNome()).thenReturn(DETALHE);
            when(item.getTipo()).thenReturn(null);

            when(record.getItemRemessa()).thenReturn(item);
            when(record.getNumeroRegistro()).thenReturn(3);
            when(record.getExceptionList()).thenReturn(null);

            List<ValidateItemRemessaDTO> itens = new ArrayList<>();

            boolean resultado = resource.processaRegistros(
                    List.of(record),
                    true,
                    itens
            );

            assertFalse(resultado);
            assertEquals(
                    EnumSituacaoValidacao.INVALIDO,
                    itens.get(0).getSituacao()
            );
        }

        @Test
        void deveInvalidarArquivoQuandoExistirInconsistencia() {
            ItemRemessa item = mock(ItemRemessa.class);
            RecordDTO record = mock(RecordDTO.class);

            Map<String, String> excecoes = new LinkedHashMap<>();
            excecoes.put("E001", AGENCIA);

            when(item.getSituacao()).thenReturn(null);
            when(item.getNome()).thenReturn(DETALHE);
            when(item.getTipo()).thenReturn(null);

            when(record.getItemRemessa()).thenReturn(item);
            when(record.getNumeroRegistro()).thenReturn(4);
            when(record.getExceptionList()).thenReturn(excecoes);

            when(beanService.loadErrorCode(
                    BeanService.VERSAO_3CX,
                    "E001"
            )).thenReturn(AGENCIA_INVALIDA);

            List<ValidateItemRemessaDTO> itens = new ArrayList<>();

            boolean resultado = resource.processaRegistros(
                    List.of(record),
                    true,
                    itens
            );

            assertFalse(resultado);
            assertEquals(
                    EnumSituacaoValidacao.INVALIDO,
                    itens.get(0).getSituacao()
            );
            assertEquals(1, itens.get(0).getInconsistencias().size());
        }
    }

    @Nested
    class ProcessaInvalidateTest {

        @Test
        void deveExecutarValidacoesNaOrdemCorreta() {
            List<RecordDTO> registros = new ArrayList<>();
            Remessa remessa = mock(Remessa.class);

            when(geradorRemessaService.verificaHeader(false, registros))
                    .thenReturn(true);

            when(geradorRemessaService.verificaFooter(true, registros))
                    .thenReturn(false);

            when(geradorRemessaService.verificaEstruturaArquivo(
                    false,
                    registros,
                    true
            )).thenReturn(true);

            resource.processaInvalidate(registros, remessa);

            InOrder ordem = inOrder(geradorRemessaService);

            ordem.verify(geradorRemessaService)
                    .verificaHeader(false, registros);

            ordem.verify(geradorRemessaService)
                    .verificaFooter(true, registros);

            ordem.verify(geradorRemessaService)
                    .verificaEstruturaArquivo(false, registros, true);

            ordem.verify(geradorRemessaService)
                    .processaInvalidateAll(
                            remessa,
                            true,
                            registros,
                            true
                    );
        }
    }

    @Nested
    class ProcessaInconsistenciasTest {

        @Test
        void deveRetornarNullQuandoMapaForNull() {
            RecordDTO record = mock(RecordDTO.class);

            when(record.getExceptionList()).thenReturn(null);

            List<ValidateItemRemessaExceptionDTO> resultado =
                    resource.processaInconsistencias(record);

            assertNull(resultado);
            verifyNoInteractions(beanService);
        }

        @Test
        void deveRetornarListaVaziaQuandoMapaForVazio() {
            RecordDTO record = mock(RecordDTO.class);

            when(record.getExceptionList())
                    .thenReturn(Collections.emptyMap());

            List<ValidateItemRemessaExceptionDTO> resultado =
                    resource.processaInconsistencias(record);

            assertTrue(resultado.isEmpty());
            verifyNoInteractions(beanService);
        }

        @Test
        void deveConverterExcecoesEmInconsistencias() {
            RecordDTO record = mock(RecordDTO.class);

            Map<String, String> excecoes = new LinkedHashMap<>();
            excecoes.put("E001", AGENCIA);
            excecoes.put("E002", "conta");

            when(record.getExceptionList()).thenReturn(excecoes);

            when(beanService.loadErrorCode(
                    BeanService.VERSAO_3CX,
                    "E001"
            )).thenReturn(AGENCIA_INVALIDA);

            when(beanService.loadErrorCode(
                    BeanService.VERSAO_3CX,
                    "E002"
            )).thenReturn("Conta inválida");

            List<ValidateItemRemessaExceptionDTO> resultado =
                    resource.processaInconsistencias(record);

            assertEquals(2, resultado.size());

            assertEquals("E001", resultado.get(0).getCodigo());
            assertEquals(AGENCIA, resultado.get(0).getCampo());
            assertEquals(
                    AGENCIA_INVALIDA,
                    resultado.get(0).getDescricao()
            );

            assertEquals("E002", resultado.get(1).getCodigo());
            assertEquals("conta", resultado.get(1).getCampo());
            assertEquals(
                    "Conta inválida",
                    resultado.get(1).getDescricao()
            );
        }
    }

    /**
     * Use este auxiliar somente nos métodos que realmente chamam
     * responsavel.getPerfis().
     */
    private ResponsavelDTO configurarUsuarioComPerfis(
            String... perfis
    ) {
        ResponsavelDTO responsavel = mock(ResponsavelDTO.class);

        when(responsavel.getPerfis())
                .thenReturn(List.of(perfis));

        when(tokenClient.usuario())
                .thenReturn(responsavel);

        return responsavel;
    }

    /**
     * Use este auxiliar em validarRemessa, pois o método obtém o usuário
     * apenas para registrar no log e não chama getPerfis().
     */
    private ResponsavelDTO configurarUsuarioSemPerfis() {
        ResponsavelDTO responsavel = mock(ResponsavelDTO.class);

        when(tokenClient.usuario())
                .thenReturn(responsavel);

        return responsavel;
    }

    private ArquivoRemessaDTO criarMockUpload(
            Path caminho,
            String nomeArquivo
    ) {
        ArquivoRemessaDTO dto = mock(ArquivoRemessaDTO.class);
        FileUpload upload = mock(FileUpload.class);

        when(dto.getConteudo()).thenReturn(upload);
        when(upload.filePath()).thenReturn(caminho);
        when(upload.fileName()).thenReturn(nomeArquivo);

        return dto;
    }

    private Path criarArquivo(
            String nomeArquivo,
            String conteudo
    ) throws Exception {
        Path arquivo = tempDir.resolve(nomeArquivo);

        Files.writeString(
                arquivo,
                conteudo,
                StandardCharsets.UTF_8
        );

        return arquivo;
    }

    /**
     * Configura o CNAB 750 apenas no teste que o utiliza.
     *
     * Nenhum stubbing deste método fica no @BeforeEach.
     * Assim, os testes que não executam getId() não provocam
     * UnnecessaryStubbingException.
     */
    private TipoArquivoRemessa configurarTipoCnab750(
            Integer id
    ) throws Exception {
        TipoArquivoRemessa tipo750 =
                mock(TipoArquivoRemessa.class);

        when(tipo750.getId()).thenReturn(id);

        definirTipoCnab750(tipo750);
        tipoCnab750Substituido = true;

        return tipo750;
    }

    private void definirTipoCnab750(
            TipoArquivoRemessa tipo
    ) throws Exception {
        Field campo = TipoArquivoRemessa.class
                .getDeclaredField("CNAB_750");

        campo.setAccessible(true);

        if (Modifier.isFinal(campo.getModifiers())) {
            throw new IllegalStateException(
                    "O campo TipoArquivoRemessa.CNAB_750 é final. "
                            + "Inicialize-o pelo mecanismo oficial da aplicação."
            );
        }

        campo.set(null, tipo);
    }

    private void assertForbidden(Response response) {
        assertEquals(
                Response.Status.FORBIDDEN.getStatusCode(),
                response.getStatus()
        );
        assertEquals(FORBIDDEN_MESSAGE, response.getEntity());
    }

    private void assertArquivoNaoEncontrado(Response response) {
        assertEquals(
                Response.Status.BAD_REQUEST.getStatusCode(),
                response.getStatus()
        );
        assertEquals(FILE_NOT_FOUND, response.getEntity());
    }

    private void assertDownload(
            Response response,
            File arquivoEsperado,
            String nomeArquivo
    ) {
        assertEquals(
                Response.Status.OK.getStatusCode(),
                response.getStatus()
        );
        assertSame(arquivoEsperado, response.getEntity());
        assertEquals(
                "attachment; filename=\"" + nomeArquivo + "\"",
                response.getHeaderString("Content-Disposition")
        );
    }
}
