package br.gov.caixa.siacc.pix.resource;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import org.apache.http.HttpStatus;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.media.ExampleObject;
import org.eclipse.microprofile.openapi.annotations.parameters.Parameter;
import org.eclipse.microprofile.openapi.annotations.security.SecurityRequirement;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;
import org.jboss.resteasy.reactive.multipart.FileUpload;

import br.gov.caixa.siacc.pix.batch.GeradorRemessaBatch;
import br.gov.caixa.siacc.pix.dto.ArquivoRemessaDTO;
import br.gov.caixa.siacc.pix.dto.RecordDTO;
import br.gov.caixa.siacc.pix.dto.ValidateItemRemessaDTO;
import br.gov.caixa.siacc.pix.dto.ValidateItemRemessaExceptionDTO;
import br.gov.caixa.siacc.pix.dto.ValidateRemessaDTO;
import br.gov.caixa.siacc.pix.enums.EnumSituacaoValidacao;
import br.gov.caixa.siacc.pix.service.ArquivoService;
import br.gov.caixa.siacc.pix.service.BeanService;
import br.gov.caixa.siacc.pix.service.GeradorRemessaService;
import br.gov.caixa.siacc.pix.suporte.annotation.RequestInterceptor;
import br.gov.caixa.siacc.pix.suporte.client.dto.ResponsavelDTO;
import br.gov.caixa.siacc.pix.suporte.client.dto.ResponseDTO;
import br.gov.caixa.siacc.pix.suporte.db.entity.ItemRemessa;
import br.gov.caixa.siacc.pix.suporte.db.entity.Remessa;
import br.gov.caixa.siacc.pix.suporte.db.entity.TipoArquivoRemessa;
import br.gov.caixa.siacc.pix.suporte.db.enums.EnumSituacaoItemRemessa;
import br.gov.caixa.siacc.pix.suporte.enums.Environment;
import br.gov.caixa.siacc.pix.suporte.helper.OpenAPIFilter;
import br.gov.caixa.siacc.pix.suporte.security.TokenClient;
import br.gov.caixa.siacc.pix.suporte.util.SystemProperties;
import br.gov.caixa.siacc.pix.utils.VerificadorDeAmbiente;
import io.quarkus.security.Authenticated;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.Response.ResponseBuilder;
import jakarta.ws.rs.core.Response.Status;
import lombok.extern.slf4j.Slf4j;

@Tag(name = "1. API Gerador", description = "Gerador de Remessas")
@Path("/gerador")
@Authenticated
//@PermitAll
@SecurityRequirement(name = OpenAPIFilter.SSO_SCHEMA)
@SecurityRequirement(name = OpenAPIFilter.LOGIN_SCHEMA)
@Slf4j
public class GeradorRemessaResource {

	private static final String ARQUIVO_SELECIONADO_JA_EXISTE = "O arquivo selecionado já existe";
	private static final String NAO_FOI_POSSIVEL_CARREGAR_O_ARQUIVO_SELECIONADO = "Não foi possivel carregar o arquivo selecionado";
	private static final String FALHA_AO_CARREGAR_ARQUIVO = "Falha ao carregar arquivo";
	private static final String ENABLE = "ATIVAR";
	private static final String DISABLE = "DESATIVAR";
	private static final String ACC_MATRIZ = "ACC_MATRIZ";
	private static final String ACC_GESTOR = "ACC_GESTOR";
	private static final String ACC_ADMIN = "ACC_ADMIN";
	private static final String FORBIDDEN_MESSAGE = "O usuário não possui o perfil necessário para uso deste recurso";
	private static final Object FILE_NOT_FOUND = "O arquivo solicitado não foi localizado";
	private static final String CONTENT_DISPOSITION = "Content-Disposition";
	private static final String ATTACH_FILE =  "attachment; filename=\"";

	SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
	
    @Inject
    TokenClient tokenClient;
    
	@Inject
	BeanService beanService;

	@Inject
	GeradorRemessaBatch geradorRemessaBatch;

	@Inject
	VerificadorDeAmbiente verificadorDeAmbiente;

	@Inject
	GeradorRemessaService geradorRemessaService;
	
	@Inject
	SystemProperties systemProperties;
	
	@Inject
	ArquivoService arquivoService;

    
    @ConfigProperty(name = "SIACC.BATCH.REMESSA.GERADOR.CARREGADO")
    public String arquivoProcessado;
    
    @ConfigProperty(name = "SIACC.BATCH.REMESSA.GERADOR.PADRAO.ARQUIVO")
    public String filePattern;

    @ConfigProperty(name = "SIACC.BATCH.REMESSA.GERADOR.PADRAO.AMIGAVEL")
    public String friendlyPattern;    
    
    @ConfigProperty(name = "SIACC.BATCH.REMESSA.GERADOR.PADRAO.APELIDO.REMESSA")
    public String hubPattern;

	@PUT
	@Path("/{status}")
	@RequestInterceptor(alias = "Switch")
	@Operation(summary = "Configurar", description = "Ativar/Desativar geração batch de remessa")
	public Response geradorBatchSwitch(
			@Parameter(description = "Configurar", examples = { @ExampleObject(name = ENABLE, value = ENABLE),
					@ExampleObject(name = DISABLE, value = DISABLE) }) @PathParam("status") String status) {
		log.trace("geradorBatchSwitch({})", status);

		verificadorDeAmbiente.validarAmbiente();

		if (status.equalsIgnoreCase(ENABLE) == false && status.equalsIgnoreCase(DISABLE) == false) {
			return Response.status(HttpStatus.SC_BAD_REQUEST).entity("o valor informado não é válido").build();
		}

		if (status.equalsIgnoreCase(ENABLE)) {
			log.trace("geradorBatchSwitch({}):", status, true);

			geradorRemessaBatch.setAgendamentoEnabled(true);
			ResponseDTO result = ResponseDTO.builder().mensagem("Batch - ATIVADO").build();
			return Response.ok().entity(result).build();

		} else {
			log.trace("geradorBatchSwitch({}):", status, false);

			geradorRemessaBatch.setAgendamentoEnabled(false);

			ResponseDTO result = ResponseDTO.builder().mensagem("Batch - DESATIVADO").build();
			return Response.ok().entity(result).build();

		}

	}

	@POST
	@Operation(summary = "Executar", description = "Executar geração batch de remessa")
	@Produces(MediaType.APPLICATION_JSON)
	public Response executarRemessa() {
//		verificadorDeAmbiente.validarAmbiente();
		ResponsavelDTO responsavel = tokenClient.usuario();
		List<String> perfis = responsavel.getPerfis();
		if (perfis.contains(ACC_MATRIZ) == false && 
			perfis.contains(ACC_GESTOR) == false &&  
			(systemProperties.getApplicationEnvironment() == Environment.DES  && perfis.contains(ACC_ADMIN) == false)) {
			return Response.status(Status.FORBIDDEN).entity(FORBIDDEN_MESSAGE).build();
		}
		
		log.info("Executar geração de remessas realizado por {}", responsavel);

		geradorRemessaBatch.geradorRemessas();

		return Response.ok("Processamento de remessa concluido").build();
	}
	
	@GET
	@Path("/downloadResultadoScript/{nomeResultadoScript}")
	@Produces(MediaType.APPLICATION_OCTET_STREAM)
	@Operation(summary = "Download do resultado do Script de Remessa", description = "Baixa o arquivo de resultado do script da remessa")
	public Response downloadRemessaResultadoScript(@PathParam("nomeResultadoScript") String nomeResultadoScript) {
		log.trace("downloadRemessaResultadoScript({})", nomeResultadoScript);

//		verificadorDeAmbiente.validarAmbiente();
		ResponsavelDTO responsavel = tokenClient.usuario();
		List<String> perfis = responsavel.getPerfis();
		if (perfis.contains(ACC_MATRIZ) == false && perfis.contains(ACC_GESTOR) == false) {
			return Response.status(Status.FORBIDDEN).entity(FORBIDDEN_MESSAGE).build();
		}		
		
		log.info("Download do arquivo de resultado do script de remessa {} realizado por {}", nomeResultadoScript,  responsavel);

		arquivoService.verificaCaminhoCopiado();
		
		File arquivo = arquivoService.verificaArquivoCopiado(nomeResultadoScript);
		if (arquivo == null || arquivo.exists() == false) {
			return Response.status(Status.BAD_REQUEST).entity(FILE_NOT_FOUND).build();
		}
	     
	    ResponseBuilder response = Response.ok((Object) arquivo);
	    response.header(CONTENT_DISPOSITION, ATTACH_FILE + nomeResultadoScript + "\"");
	    return response.build();

	}
	
	@GET
	@Path("/downloadScript/{nomeScript}")
	@Produces(MediaType.APPLICATION_OCTET_STREAM)
	@Operation(summary = "Download do script Remessa", description = "Baixa o arquivo de script da remessa")
	public Response downloadRemessaScript(@PathParam("nomeScript") String nomeScript) {
		log.trace("downloadRemessaScript({})", nomeScript);

//		verificadorDeAmbiente.validarAmbiente();
		ResponsavelDTO responsavel = tokenClient.usuario();
		List<String> perfis = responsavel.getPerfis();
		if (perfis.contains(ACC_MATRIZ) == false && perfis.contains(ACC_GESTOR) == false) {
			return Response.status(Status.FORBIDDEN).entity(FORBIDDEN_MESSAGE).build();
		}		
		
		log.info("Download do arquivo de script de remessa {} realizado por {}", nomeScript,  responsavel);

		arquivoService.verificaCaminhoRetorno();
		
		File arquivo = arquivoService.verificaArquivoRetorno(nomeScript);
		if (arquivo == null || arquivo.exists() == false) {
			return Response.status(Status.BAD_REQUEST).entity(FILE_NOT_FOUND).build();
		}
		
		log.info("download do script: {}", arquivo.getAbsolutePath());
	     
	    ResponseBuilder response = Response.ok((Object) arquivo);
	    response.header(CONTENT_DISPOSITION, ATTACH_FILE + nomeScript + "\"");
	    return response.build();

	}
	
	@GET
	@Path("/downloadControle/{nomeControle}")
	@Produces(MediaType.APPLICATION_OCTET_STREAM)
	@Operation(summary = "Controle Remessa Download", description = "Baixa o arquivo de controle da remessa")
	public Response downloadRemessaControle(@PathParam("nomeControle") String nomeRetorno) {
		log.trace("downloadRemessaRetorno({})", nomeRetorno);

//		verificadorDeAmbiente.validarAmbiente();
		ResponsavelDTO responsavel = tokenClient.usuario();
		List<String> perfis = responsavel.getPerfis();
		if (perfis.contains(ACC_MATRIZ) == false && perfis.contains(ACC_GESTOR) == false) {
			return Response.status(Status.FORBIDDEN).entity(FORBIDDEN_MESSAGE).build();
		}		
		
		log.info("Download do arquivo de controle de remessa {} realizado por {}", nomeRetorno,  responsavel);

		arquivoService.verificaCaminhoRetorno();
		
		File arquivo = arquivoService.verificaArquivoRetorno(nomeRetorno);
		if (arquivo == null || arquivo.exists() == false) {
			return Response.status(Status.BAD_REQUEST).entity(FILE_NOT_FOUND).build();
		}
	     
		log.info("download do controle: {}", arquivo.getAbsolutePath());
		
	    ResponseBuilder response = Response.ok((Object) arquivo);
	    response.header(CONTENT_DISPOSITION, ATTACH_FILE + nomeRetorno + "\"");
	    return response.build();

	}
	
	@GET
	@Path("/downloadRetorno/{nomeRetorno}")
	@Produces(MediaType.APPLICATION_OCTET_STREAM)
	@Operation(summary = "Retorno Remessa Download", description = "Baixa o arquivo de retorno da remessa")
	public Response downloadRemessaRetorno(@PathParam("nomeRetorno") String nomeRetorno) {
		log.trace("downloadRemessaRetorno({})", nomeRetorno);

//		verificadorDeAmbiente.validarAmbiente();
		ResponsavelDTO responsavel = tokenClient.usuario();
		List<String> perfis = responsavel.getPerfis();
		if (perfis.contains(ACC_MATRIZ) == false && perfis.contains(ACC_GESTOR) == false) {
			return Response.status(Status.FORBIDDEN).entity(FORBIDDEN_MESSAGE).build();
		}		
		
		log.info("Download do arquivo de retorno de remessa {} realizado por {}", nomeRetorno,  responsavel);

		arquivoService.verificaCaminhoRetorno();
		
		File arquivo = arquivoService.verificaArquivoRetorno(nomeRetorno);
		if (arquivo == null || arquivo.exists() == false) {
			return Response.status(Status.BAD_REQUEST).entity(FILE_NOT_FOUND).build();
		}
	     
		log.info("download do retorno: {}", arquivo.getAbsolutePath());
		
	    ResponseBuilder response = Response.ok((Object) arquivo);
	    response.header(CONTENT_DISPOSITION, ATTACH_FILE + nomeRetorno + "\"");
	    return response.build();

	}

	
	@GET
	@Path("/downloadRemessa/{nomeRemessa}")
	@Produces(MediaType.APPLICATION_OCTET_STREAM)
	@Operation(summary = "Baixar arquivo", description = "Baixa o arquivo de remessa")
	public Response downloadRemessa(@PathParam("nomeRemessa") String nomeRemessa) {
		log.trace("downloadRemessa({})", nomeRemessa);

//		verificadorDeAmbiente.validarAmbiente();

		ResponsavelDTO responsavel = tokenClient.usuario();
		List<String> perfis = responsavel.getPerfis();
		if (perfis.contains(ACC_MATRIZ) == false && perfis.contains(ACC_GESTOR) == false) {
			return Response.status(Status.FORBIDDEN).entity(FORBIDDEN_MESSAGE).build();
		}
		
		log.info("Download do arquivo de remessa {} realizado por {}", nomeRemessa,  responsavel);
		
		arquivoService.verificaCaminhoRemessa();
		
		File arquivo = arquivoService.verificaArquivoRemessa(nomeRemessa);
		if (arquivo == null || arquivo.exists() == false) {
			arquivo = arquivoService.verificaArquivoRemessa(arquivoProcessado + nomeRemessa);
			if (arquivo == null || arquivo.exists() == false) {
				return Response.status(Status.BAD_REQUEST).entity(FILE_NOT_FOUND).build();
			}			
		}
	     
		log.info("download da remessa: {}", arquivo.getAbsolutePath());
		
	    ResponseBuilder response = Response.ok((Object) arquivo);
	    response.header(CONTENT_DISPOSITION, ATTACH_FILE + nomeRemessa + "\"");
	    return response.build();

	}	

	@POST
	@Path("/upload")
	@Operation(summary = "Enviar Arquivo", description = "Enviar arquivo de remessa")
	//@Consumes(MediaType.APPLICATION_JSON)
	@Consumes(MediaType.MULTIPART_FORM_DATA)
	@Produces(MediaType.TEXT_PLAIN)
	public Response enviarRemessa( ArquivoRemessaDTO arquivoRemessaDTO ) {
		log.info("enviarRemessa: {}", arquivoRemessaDTO);
		
		//verificadorDeAmbiente.validarAmbiente(); 
		
		ResponsavelDTO responsavel = tokenClient.usuario();
		List<String> perfis = responsavel.getPerfis();
		if (perfis.contains(ACC_MATRIZ) == false && perfis.contains(ACC_GESTOR) == false && perfis.contains(ACC_ADMIN) == false) {
			return Response.status(Status.FORBIDDEN).entity(FORBIDDEN_MESSAGE).build();
		}
				
		FileUpload file = arquivoRemessaDTO.getConteudo();
		byte[] data;
		try {
			data = Files.readAllBytes(file.filePath());
		} catch (IOException e) {
			log.error(FALHA_AO_CARREGAR_ARQUIVO, e);
			return Response.status(Status.BAD_REQUEST).entity(NAO_FOI_POSSIVEL_CARREGAR_O_ARQUIVO_SELECIONADO).build();
		}
		
		arquivoService.verificaCaminhoRemessa();
		
		TipoArquivoRemessa tipoArquivo = geradorRemessaService.identificarTipoArquivoRemessa(data, file.fileName());
		
		if (tipoArquivo == null ) {
			return Response.status(Status.BAD_REQUEST).entity("Formato do arquivo selecionado não reconhecido").build();
		}
		
		
		String caminhoRemessa;
		if (tipoArquivo.getId() == TipoArquivoRemessa.CNAB_750.getId()) {
			caminhoRemessa = arquivoService.getCaminhoRemessaManual750();
		} else {
			caminhoRemessa = arquivoService.getCaminhoRemessaManual150();
		}
		
		String nomeArquivo = caminhoRemessa + File.separator  + file.fileName();
		File arquivo = new File(nomeArquivo);
		if (arquivo.exists()) {
			return Response.status(Status.BAD_REQUEST).entity(ARQUIVO_SELECIONADO_JA_EXISTE).build();
		}
		
		log.info("upload da remessa: {}", arquivo.getAbsolutePath());

		String nomeArquivoProcessado = arquivoProcessado + file.fileName();		
		File arquivoProcessado = new File(caminhoRemessa + File.separator  + nomeArquivoProcessado);
		if (arquivoProcessado.exists()) {
			return Response.status(Status.BAD_REQUEST).entity(ARQUIVO_SELECIONADO_JA_EXISTE).build();
		}
		
		try (OutputStream stream = new FileOutputStream(nomeArquivo)) {
			stream.write(data);
		} catch (Exception e) {
			log.error("Falha ao gravar o arquivo {} ", nomeArquivo, e);
			return Response.status(Status.BAD_REQUEST).entity("Falha ao gravar o arquivo").build();
		}

		log.info("Upload do arquivo {} realizado por {}", nomeArquivo, responsavel); 

		return Response.ok("Arquivo de remessa recebido com sucesso").build();
	}
	
	@POST
	@Path("/upload-automatico")
	@Operation(summary = "Enviar Arquivo Automatico", description = "Enviar arquivo de remessa para pasta de processamento no mainframe (somente NPRD)")
	//@Consumes(MediaType.APPLICATION_JSON)
	@Consumes(MediaType.MULTIPART_FORM_DATA)
	@Produces(MediaType.TEXT_PLAIN)
	public Response enviarRemessaAutomatico( ArquivoRemessaDTO arquivoRemessaDTO ) {
		log.info("enviarRemessaAutomatico: {}", arquivoRemessaDTO);
		
		verificadorDeAmbiente.validarAmbiente(); 
		
		ResponsavelDTO responsavel = tokenClient.usuario();
		List<String> perfis = responsavel.getPerfis();
		if (perfis.contains(ACC_MATRIZ) == false && perfis.contains(ACC_GESTOR) == false && perfis.contains(ACC_ADMIN) == false) {
			return Response.status(Status.FORBIDDEN).entity(FORBIDDEN_MESSAGE).build();
		}
				
		FileUpload file = arquivoRemessaDTO.getConteudo();
		byte[] data;
		try {
			data = Files.readAllBytes(file.filePath());
		} catch (IOException e) {
			log.error(FALHA_AO_CARREGAR_ARQUIVO, e);
			return Response.status(Status.BAD_REQUEST).entity(NAO_FOI_POSSIVEL_CARREGAR_O_ARQUIVO_SELECIONADO).build();
		}
		
		arquivoService.verificaCaminhoRemessa();
		
		TipoArquivoRemessa tipoArquivo = geradorRemessaService.identificarTipoArquivoRemessa(data, file.fileName());
		
		if (tipoArquivo == null ) {
			return Response.status(Status.BAD_REQUEST).entity("Formato do arquivo selecionado não reconhecido").build();
		}
		
		
		String caminhoRemessa;
		if (tipoArquivo.getId() == TipoArquivoRemessa.CNAB_750.getId()) {
			caminhoRemessa = arquivoService.getCaminhoRemessa750();
		} else {
			caminhoRemessa = arquivoService.getCaminhoRemessa150();
		}
		
		String nomeArquivo = caminhoRemessa + File.separator  + file.fileName();
		File arquivo = new File(nomeArquivo);
		if (arquivo.exists()) {
			return Response.status(Status.BAD_REQUEST).entity(ARQUIVO_SELECIONADO_JA_EXISTE).build();
		}
		
		log.info("upload-automatico da remessa: {}", arquivo.getAbsolutePath());

		String nomeArquivoProcessado = arquivoProcessado + file.fileName();		
		File arquivoProcessado = new File(caminhoRemessa + File.separator  + nomeArquivoProcessado);
		if (arquivoProcessado.exists()) {
			return Response.status(Status.BAD_REQUEST).entity(ARQUIVO_SELECIONADO_JA_EXISTE).build();
		}
		
		try (OutputStream stream = new FileOutputStream(nomeArquivo)) {
			stream.write(data);
		} catch (Exception e) {
			log.error("Falha ao gravar o arquivo {} ", nomeArquivo, e);
			return Response.status(Status.BAD_REQUEST).entity("Falha ao gravar o arquivo").build();
		}

		log.info("Upload do arquivo {} realizado por {}", nomeArquivo, responsavel); 

		return Response.ok("Arquivo de remessa recebido com sucesso").build();
	}
	
	@POST
	@Path("/validar")
	@Operation(summary = "Validar Arquivo", description = "Enviar arquivo de remessa para validação")
	//@Consumes(MediaType.APPLICATION_JSON)
	@Consumes(MediaType.MULTIPART_FORM_DATA)
	@Produces(MediaType.APPLICATION_JSON)
	public Response validarRemessa( ArquivoRemessaDTO arquivoRemessaDTO ) {
		log.info("validarRemessa: {}", arquivoRemessaDTO);
				
		//byte[] data = Base64.getDecoder().decode(arquivoRemessaDTO.getConteudo());
		
		FileUpload arquivo = arquivoRemessaDTO.getConteudo();
		
		String nomeArquivo = arquivo.fileName();
		
		if (nomeArquivo.matches(filePattern) == false) {
			return Response.status(Status.BAD_REQUEST).entity("O arquivo selecionado esta fora do padrão pré-definido: " + friendlyPattern).build();
		}
		
		ResponsavelDTO responsavel = tokenClient.usuario();
		log.info("Validacao do arquivo de remessa {} realizado por {}", nomeArquivo,  responsavel);
		
		
		List<String> registros;
		try {
			registros = Files.readAllLines(arquivo.filePath(), Charset.forName("UTF-8"));
		} catch (IOException e) {
			log.error(FALHA_AO_CARREGAR_ARQUIVO, e);
			return Response.status(Status.BAD_REQUEST).entity(NAO_FOI_POSSIVEL_CARREGAR_O_ARQUIVO_SELECIONADO).build();
		}
	
		Map<String,RecordDTO> sharedData = new HashMap<>();		
		List<RecordDTO> listaRegistros = new ArrayList<>();
		
		int numeroSequencial = 0;
		RecordDTO previousRecord = null;
		Remessa remessa = Remessa.builder().build();
		remessa.setNomeArquivo(arquivo.fileName());
		remessa.setDataHoraEntrada(LocalDateTime.now());
		
		TipoArquivoRemessa tipoArquivo = geradorRemessaService.identificarTipoRemessa(registros.get(0));
		remessa.setTipoArquivo(tipoArquivo);

		boolean arquivoValido = true; 
		for( String registro: registros) {
			numeroSequencial += 1; 
			
			if (registro.endsWith("\r") && registro.length() > 0) {
				registro = registro.substring(0, registro.length() -1);
			}
			
			RecordDTO recordDto = geradorRemessaService.processaItemRemessa(numeroSequencial, registro, remessa, sharedData, previousRecord, listaRegistros, true);
			listaRegistros.add(recordDto);
			
			
			previousRecord = recordDto;			
		}
		
		processaInvalidate(listaRegistros, remessa);
		
		
		List<ValidateItemRemessaDTO> listaItemRemessa = new ArrayList<>();
		arquivoValido = processaRegistros(listaRegistros, arquivoValido, listaItemRemessa);
		
		EnumSituacaoValidacao situacaoRemessa;
		if (arquivoValido == true) {
			situacaoRemessa = EnumSituacaoValidacao.VALIDO;
		} else {
			situacaoRemessa = EnumSituacaoValidacao.INVALIDO;
		}		
		
		String nometipoArquivo = remessa.getTipoArquivo() != null?remessa.getTipoArquivo().getNome(): "DESCONHECIDO"
			;
		ValidateRemessaDTO result = ValidateRemessaDTO.builder()
				.nomeArquivo(remessa.getNomeArquivo())
				.tipoArquivo(nometipoArquivo )
				.convenio(remessa.getConvenio())
				.numRemessa(remessa.getSequencial())
				.dataValidacao(remessa.getDataHoraEntrada())
				.qtdRegistros(numeroSequencial)
				.situacao(situacaoRemessa)
				.registros(listaItemRemessa)
				.build();

		return Response.ok(result).build();
	}



	public boolean processaRegistros(List<RecordDTO> listaRegistros, boolean arquivoValido,
			List<ValidateItemRemessaDTO> listaItemRemessa) {
		for (RecordDTO recordDto: listaRegistros) {
			ItemRemessa itemRemessa = recordDto.getItemRemessa();
			
			EnumSituacaoValidacao situacaoItemRemessa;
			if (itemRemessa.getSituacao() == EnumSituacaoItemRemessa.ERRO || 
				itemRemessa.getSituacao() == EnumSituacaoItemRemessa.INVALIDO) {
				situacaoItemRemessa = EnumSituacaoValidacao.INVALIDO;
				arquivoValido = false;
			} else {
				situacaoItemRemessa = EnumSituacaoValidacao.VALIDO;
			}
			
			List<ValidateItemRemessaExceptionDTO> inconsistencias = processaInconsistencias(recordDto);
			
			if (Objects.nonNull(inconsistencias) && inconsistencias.isEmpty() == false) {
				situacaoItemRemessa = EnumSituacaoValidacao.INVALIDO;
				arquivoValido = false;
			}
			
			ValidateItemRemessaDTO validateItemRemessa = ValidateItemRemessaDTO.builder()
					.nome(itemRemessa.getNome())
					.numero(recordDto.getNumeroRegistro())
					.situacao(situacaoItemRemessa)
					.tipo(Objects.nonNull(itemRemessa.getTipo()) ? itemRemessa.getTipo().name(): null)
					.inconsistencias(inconsistencias)
					.build();
			
			listaItemRemessa.add(validateItemRemessa);			
		}
		return arquivoValido;
	}

	public void processaInvalidate(List<RecordDTO> listaRegistros, Remessa remessa) {
		boolean invalidateAll = false;
		
		invalidateAll = geradorRemessaService.verificaHeader(invalidateAll, listaRegistros);
		
		invalidateAll = geradorRemessaService.verificaFooter(invalidateAll, listaRegistros);				
		
		invalidateAll = geradorRemessaService.verificaEstruturaArquivo(invalidateAll, listaRegistros, true);
		
		geradorRemessaService.processaInvalidateAll(remessa, invalidateAll, listaRegistros, true);
	}

	public List<ValidateItemRemessaExceptionDTO> processaInconsistencias(RecordDTO recordDto) {
		Map<String, String> exceptionList = recordDto.getExceptionList();
		List<ValidateItemRemessaExceptionDTO> inconsistencias;
		
		if (Objects.nonNull(exceptionList)) {
			inconsistencias = new ArrayList<>();
			for (String key: exceptionList.keySet()) {
				
				String value = exceptionList.get(key);					
				String descricao = beanService.loadErrorCode(BeanService.VERSAO_3CX, key);
				
				ValidateItemRemessaExceptionDTO inconsistencia = ValidateItemRemessaExceptionDTO.builder()
						.codigo(key)
						.campo(value)
						.descricao(descricao)
						.build();
				inconsistencias.add(inconsistencia);
			}
		} else {
			inconsistencias = null;
		}
		return inconsistencias;
	}

}
