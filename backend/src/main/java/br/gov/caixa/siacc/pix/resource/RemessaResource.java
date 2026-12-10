package br.gov.caixa.siacc.pix.resource;

import java.io.File;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

import org.beanio.UnidentifiedRecordException;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.media.ExampleObject;
import org.eclipse.microprofile.openapi.annotations.parameters.Parameter;
import org.eclipse.microprofile.openapi.annotations.security.SecurityRequirement;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;

import br.gov.caixa.siacc.pix.batch.GeradorRemessaBatch;
import br.gov.caixa.siacc.pix.dto.CodigoErroDTO;
import br.gov.caixa.siacc.pix.dto.ConsolidadoConsultaDTO;
import br.gov.caixa.siacc.pix.service.ArquivoService;
import br.gov.caixa.siacc.pix.service.BeanService;
import br.gov.caixa.siacc.pix.service.ControleService;
import br.gov.caixa.siacc.pix.service.GeradorRemessaService;
import br.gov.caixa.siacc.pix.service.ProcessarConteudoArquivoRetorno;
import br.gov.caixa.siacc.pix.service.RepositorioConsolidadoService;
import br.gov.caixa.siacc.pix.suporte.client.dto.ResponsavelDTO;
import br.gov.caixa.siacc.pix.suporte.db.Generated;
import br.gov.caixa.siacc.pix.suporte.db.entity.EvolucaoSituacaoItemRemessa;
import br.gov.caixa.siacc.pix.suporte.db.entity.EvolucaoSituacaoRemessa;
import br.gov.caixa.siacc.pix.suporte.db.entity.IntegracaoItemRemessa;
import br.gov.caixa.siacc.pix.suporte.db.entity.ItemRemessa;
import br.gov.caixa.siacc.pix.suporte.db.entity.OcorrenciaItemRemessa;
import br.gov.caixa.siacc.pix.suporte.db.entity.Remessa;
import br.gov.caixa.siacc.pix.suporte.db.entity.ConsolidadoPixAutomatico;
import br.gov.caixa.siacc.pix.suporte.enums.Environment;
import br.gov.caixa.siacc.pix.suporte.exception.SiaccException;
import br.gov.caixa.siacc.pix.suporte.helper.OpenAPIFilter;
import br.gov.caixa.siacc.pix.suporte.security.TokenClient;
import br.gov.caixa.siacc.pix.suporte.util.SystemProperties;
import br.gov.caixa.siacc.pix.util.DateTimeUtil;
import br.gov.caixa.siacc.pix.util.TupleUtil;
import br.gov.caixa.siacc.pix.utils.StringUtil;
import br.gov.caixa.siacc.pix.utils.VerificadorDeAmbiente;
import io.quarkus.hibernate.orm.panache.Panache;
import io.quarkus.security.Authenticated;
import jakarta.inject.Inject;
import jakarta.persistence.Tuple;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.Response.Status;
import lombok.extern.slf4j.Slf4j;

@Tag(name = "4. API Consulta", description = "Consulta de Remessas")
@Path("/consulta")
@Authenticated
//@PermitAll
@SecurityRequirement(name = OpenAPIFilter.SSO_SCHEMA)
@SecurityRequirement(name = OpenAPIFilter.LOGIN_SCHEMA)
@Slf4j
@Generated //TODO: remover quando a solucao estiver aprovada
public class RemessaResource {

	private static final String ITEM_REMESSA_REMESSA_ID = "itemRemessa.remessa.id";

	private static final String FALHA_PROCESSAR = "Falha ao processar requisicao";

	private static final String ITEMREMESSAID = "itemRemessaId";
	
	private static final String ACC_MATRIZ = "ACC_MATRIZ";
	private static final String ACC_GESTOR = "ACC_GESTOR";
	private static final String ACC_ADMIN = "ACC_ADMIN";
	
	private static final String FORBIDDEN_MESSAGE = "O usuário não possui o perfil necessário para uso deste recurso";
	private static final String FILE_NOT_FOUND = "O arquivo solicitado não foi localizado";
	private static final String CONTENT_DISPOSITION = "Content-Disposition";
	private static final String ATTACH_FILE = "attachment; filename=\"";

	
    @ConfigProperty(name = "SIACC.BATCH.REMESSA.GERADOR.CARREGADO")
    public String arquivoProcessado;

	SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

	@Inject
	GeradorRemessaBatch geradorRemessaBatch;

	@Inject
	GeradorRemessaService geradorRemessaService;

	@Inject
	VerificadorDeAmbiente verificadorDeAmbiente;

	@Inject
	BeanService beanService;
	
    @Inject
    TokenClient tokenClient;
    
    @Inject
    ControleService controleService;
    
	@Inject
	SystemProperties systemProperties;

	@Inject
	ArquivoService arquivoService;

	@Inject
	RepositorioConsolidadoService repositorioConsolidadoService;

	@Inject
	ProcessarConteudoArquivoRetorno processarConteudoArquivoRetorno;

	@GET
	@Path("/remessa/{data}")
	@Operation(operationId = "Remessa", summary = "Consulta Remessa", description = "Executa consultas de remessa por data")
	@Produces({ MediaType.APPLICATION_JSON, MediaType.TEXT_PLAIN })
	@Transactional
	public Response remessa(@PathParam("data") String dataPesquisa) throws Exception {
		log.trace("remessa({})", dataPesquisa);
		try {
			Date dataInicio = sdf.parse(dataPesquisa);
			Date dataFim = DateTimeUtil.plusDay(dataInicio);

			String sql = "SELECT r.id as id, r.convenio as convenio, r.nomeArquivo as nomeArquivo, r.situacao as situacao, "
					+ "to_char(r.dataHoraEntrada, 'YYYY-MM-DD HH24:MI:SS') as dataHoraEntrada, "
					+ "to_char(r.dataHoraSituacao, 'YYYY-MM-DD HH24:MI:SS') as dataHoraSituacao, "
					+ "r.nomeArquivoRetorno as nomeArquivoRetorno, "
					+ "r.nomeArquivoControle as nomeArquivoControle, "
					+ "r.nomeArquivoEnvio as nomeArquivoScript, "
					+ "r.nomeArquivoResultadoEnvio as nomeArquivoResultadoScript, "
					+ "to_char(r.dataHoraRetorno, 'YYYY-MM-DD HH24:MI:SS') as dataHoraRetorno, "
					+ "r.sequencial as sequencial, "
					+ "ta.nome as tipoRemessa "
					+ "FROM Remessa r "
					+ "INNER JOIN TipoArquivoRemessa ta ON ta.id = r.tipoArquivo.id "
					+ "WHERE r.dataHoraEntrada >= :dtInicio "
					+ "AND r.dataHoraEntrada < :dtFim "
					+ "AND (r.tipoArquivo.id = 1 or r.tipoArquivo.id = 2) " //Trazer apenas tipos CNAB.
					+ "ORDER BY r.dataHoraEntrada";

			TypedQuery<Tuple> query = Panache.getEntityManager().createQuery(sql, Tuple.class);

			query.setParameter("dtInicio", DateTimeUtil.getLocalDateTime(dataInicio));
			query.setParameter("dtFim", DateTimeUtil.getLocalDateTime(dataFim));

			List<Tuple> list = query.getResultList();

			ArrayNode result = TupleUtil.getData(list);
			
			for (JsonNode item: result) {
				String nomeResultadoScript = item.get("nomeArquivoResultadoScript").asText();
				
				File arquivo = arquivoService.verificaArquivoCopiado(nomeResultadoScript);
				if (arquivo == null || arquivo.exists() == false) {
					((ObjectNode)item).remove("nomeArquivoResultadoScript");
				}
			}
			
			return Response.status(Status.OK).entity(result).build();

		} catch (Exception e) {
			log.error(FALHA_PROCESSAR, e);

			return Response.status(Status.BAD_REQUEST).entity(e).build();
		}
	}

	@GET
	@Path("/remessa/{data}/{convenioId}")
	@Operation(operationId = "Remessa", summary = "Consulta Remessa por Convênio", description = "Executa consultas de remessa por data e convênio")
	@Produces({ MediaType.APPLICATION_JSON, MediaType.TEXT_PLAIN })
	@Transactional
	public Response remessaConvenio(@PathParam("data") String dataPesquisa, @PathParam("convenioId") Long convenioId)
			throws Exception {
		log.trace("remessa({})", dataPesquisa);
		try {
			Date dataInicio = sdf.parse(dataPesquisa);
			Date dataFim = DateTimeUtil.plusDay(dataInicio);

			if (Objects.isNull(convenioId))
				throw SiaccException.builder().mensagem("convenio informado não é válido").build();

			String sql = "SELECT r.id as id, r.convenio as convenio, r.nomeArquivo as nomeArquivo, r.situacao as situacao, "
					+ "to_char(r.dataHoraEntrada, 'YYYY-MM-DD HH24:MI:SS') as dataHoraEntrada, "
					+ "to_char(r.dataHoraSituacao, 'YYYY-MM-DD HH24:MI:SS') as dataHoraSituacao, "
					+ "r.nomeArquivoRetorno as nomeArquivoRetorno, "
					+ "to_char(r.dataHoraRetorno, 'YYYY-MM-DD HH24:MI:SS') as dataHoraRetorno " + "FROM Remessa r "
					+ "WHERE r.convenio = :convenio AND " + "r.dataHoraEntrada >= :dtInicio "
					+ "AND r.dataHoraEntrada < :dtFim "
					+ "AND (r.tipoArquivo.id = 1 or r.tipoArquivo.id = 2) " //Trazer apenas tipos CNAB.
					+ "ORDER BY r.dataHoraEntrada";

			TypedQuery<Tuple> query = Panache.getEntityManager().createQuery(sql, Tuple.class);

			query.setParameter("convenio", convenioId);
			query.setParameter("dtInicio", DateTimeUtil.getLocalDateTime(dataInicio));
			query.setParameter("dtFim", DateTimeUtil.getLocalDateTime(dataFim));

			List<Tuple> list = query.getResultList();

			ArrayNode result = TupleUtil.getData(list);
			return Response.status(Status.OK).entity(result).build();

		} catch (Exception e) {
			log.error(FALHA_PROCESSAR, e);

			return Response.status(Status.BAD_REQUEST).entity(e).build();
		}
	}

	@GET
	@Path("/itemRemessa/{remessaId}")
	@Operation(operationId = "ItemRemessa", summary = "Consulta Item Remessa", description = "Executa detalhamento de remessa por id")
	@Produces({ MediaType.APPLICATION_JSON, MediaType.TEXT_PLAIN })
	@Transactional
	public Response itemRemessa(@PathParam("remessaId") Long remessaId) throws Exception {
		log.trace("itemRemessa({})", remessaId);
		try {

			String sql = "SELECT ir.id as id, ir.nome as nome, ir.remessa.id as remessa, ir.metodo as metodo, ir.tipo as tipo, ir.situacao as situacao, "
					+ "iir.interacao as interacao, "
					+ "to_char(ir.dataHoraSituacao, 'YYYY-MM-DD HH24:MI:SS') as dataHoraSituacao, " // ir.conteudoRequisicao as conteudoRequisicao, "
					+ "ir.dadosRequisicao as dadosRequisicao, ir.conteudoRetorno as dadosRetorno, ir.caminho as caminho, "
					+ " ir.dependencia as dependencia " + "FROM ItemRemessa ir " + "LEFT JOIN "
					+ "(SELECT iir.itemRemessa.id as id, count(iir.itemRemessa.id) as interacao from IntegracaoItemRemessa iir GROUP BY iir.itemRemessa.id) iir "
					+ "ON iir.id = ir.id " + "WHERE ir.remessa.id = :remessaId " + "ORDER BY ir.ordem";

			TypedQuery<Tuple> query = Panache.getEntityManager().createQuery(sql, Tuple.class);

			query.setParameter("remessaId", remessaId);

			List<Tuple> list = query.getResultList();

			ArrayNode result = TupleUtil.getData(list);
			return Response.status(Status.OK).entity(result).build();

		} catch (Exception e) {
			log.error(FALHA_PROCESSAR, e);

			return Response.status(Status.BAD_REQUEST).entity(e).build();
		}
	}

	@GET
	@Path("/detalheItemRemessa/{itemRemessaId}")
	@Operation(operationId = "detalheItemRemessa", summary = "Detalhamento Integração Item Remessa", description = "Executa detalhamento de item de remessa por id")
	@Produces({ MediaType.APPLICATION_JSON, MediaType.TEXT_PLAIN })
	@Transactional
	public Response detalheItemRemessa(@PathParam(ITEMREMESSAID) Long itemRemessaId) throws Exception {
		log.trace("detalheItemRemessa({})", itemRemessaId);
		try {

			String sql = "SELECT ir.itemRemessa.id as id, ir.interacao as interacao, "
					+ "ir.codigoRetorno as codigoRetorno, ir.conteudoRetorno as conteudoRetorno, ir.conteudoRequisicao as conteudoRequisicao, "
					+ "to_char(ir.dataHoraProcessamento, 'YYYY-MM-DD HH24:MI:SS') as dataHoraProcessamento "
					+ "FROM IntegracaoItemRemessa ir WHERE ir.itemRemessa.id = :itemRemessaId "
					+ "ORDER BY ir.itemRemessa.id, ir.interacao";

			TypedQuery<Tuple> query = Panache.getEntityManager().createQuery(sql, Tuple.class);

			query.setParameter(ITEMREMESSAID, itemRemessaId);

			List<Tuple> list = query.getResultList();

			ArrayNode result = TupleUtil.getData(list);
			return Response.status(Status.OK).entity(result).build();

		} catch (Exception e) {
			log.error(FALHA_PROCESSAR, e);

			return Response.status(Status.BAD_REQUEST).entity(e).build();
		}
	}

	@GET
	@Path("/situacoesItemRemessa/{itemRemessaId}")
	@Operation(operationId = "situacoesItemRemessa", summary = "Histórico de situaçòes Item Remessa", description = "Apresenta o histõrico do item de remessa por id")
	@Produces({ MediaType.APPLICATION_JSON, MediaType.TEXT_PLAIN })
	@Transactional
	public Response situacoesItemRemessa(@PathParam(ITEMREMESSAID) Long itemRemessaId) throws Exception {
		log.trace("situacoesItemRemessa({})", itemRemessaId);
		try {

			String sql = "SELECT TO_CHAR(ir.dataHoraSituacao, 'YYYY-MM-DD HH24:MI:SS') as dataHora, sir.nome as situacao "
					+ "FROM EvolucaoSituacaoItemRemessa ir " + "JOIN SituacaoItemRemessa sir ON sir.id = ir.situacao "
					+ "WHERE ir.itemRemessa.id = :itemRemessaId ORDER BY ir.dataHoraSituacao";

			TypedQuery<Tuple> query = Panache.getEntityManager().createQuery(sql, Tuple.class);

			query.setParameter(ITEMREMESSAID, itemRemessaId);

			List<Tuple> list = query.getResultList();

			ArrayNode result = TupleUtil.getData(list);
			return Response.status(Status.OK).entity(result).build();

		} catch (Exception e) {
			log.error(FALHA_PROCESSAR, e);

			return Response.status(Status.BAD_REQUEST).entity(e).build();
		}
	}

	@GET
	@Path("/ocorrenciasItemRemessa/{itemRemessaId}")
	@Operation(operationId = "ocorrenciasItemRemessa", summary = "Ocorrências de validação do Item Remessa", description = "Apresenta as ocorrências de item de remessa por id")
	@Produces({ MediaType.APPLICATION_JSON, MediaType.TEXT_PLAIN })
	@Transactional
	public Response ocorrenciasItemRemessa(@PathParam(ITEMREMESSAID) Long itemRemessaId) throws Exception {
		log.trace("ocorrenciasItemRemessa({})", itemRemessaId);
		try {

			String sql = "SELECT ir.nuOcorrencia as id, ir.codigoRetorno as codigoRetorno, ir.descricaoRetorno as valor "
					+ "FROM OcorrenciaItemRemessa ir WHERE ir.itemRemessa.id = :itemRemessaId ORDER BY ir.nuOcorrencia";

			TypedQuery<Tuple> query = Panache.getEntityManager().createQuery(sql, Tuple.class);

			query.setParameter(ITEMREMESSAID, itemRemessaId);

			List<Tuple> list = query.getResultList();

			ArrayNode result = TupleUtil.getData(list);
			for (JsonNode item : result) {
				JsonNode itemCodigoRetorno = item.get("codigoRetorno");
				String codigoRetorno = StringUtil.padLeft(itemCodigoRetorno.asText(), 3);
				String descricaoRetorno = beanService.loadErrorCode(BeanService.VERSAO_3CX, codigoRetorno);
				((ObjectNode) item).put("codigoRetorno", codigoRetorno);
				((ObjectNode) item).put("descricaoRetorno", descricaoRetorno);
			}

			return Response.status(Status.OK).entity(result).build();
		} catch (Exception e) {
			log.error(FALHA_PROCESSAR, e);

			return Response.status(Status.BAD_REQUEST).entity(e).build();
		}
	}

	@DELETE
	@Path("/reiniciarRemessa")
	@Operation(operationId = "reiniciarRemessa", summary = "Reiniciar processamento de remessa", description = "Reiniciar persistencia e arquivos de remessa")
	@Produces({ MediaType.APPLICATION_JSON, MediaType.TEXT_PLAIN })
	@Transactional
	public Response reiniciarRemessa() throws Exception {
		log.trace("reiniciarRemessa()");
		try {
			
//			verificadorDeAmbiente.validarAmbiente();
			
			ResponsavelDTO responsavel = tokenClient.usuario();
			List<String> perfis = responsavel.getPerfis();
			if (perfis.contains(ACC_MATRIZ) == false && 
					perfis.contains(ACC_GESTOR) == false &&
				(systemProperties.getApplicationEnvironment() == Environment.DES  && perfis.contains(ACC_ADMIN) == false)){
				return Response.status(Status.FORBIDDEN).entity(FORBIDDEN_MESSAGE).build();
			}		
			
			log.info("Exclusao de remessas realizado por {}", responsavel);
			
			limparBanco();

			arquivoService.removerArquivosRemessa();
			
			arquivoService.removerArquivosRetorno();
			

			return Response.status(Status.OK).entity("Reinicialização de Remessa concluída").build();

		} catch (Exception e) {
			log.error(FALHA_PROCESSAR, e);

			return Response.status(Status.BAD_REQUEST).entity(e).build();
		}
	}
	
	@DELETE
	@Path("/removerRemessa/{idRemessa}")
	@Operation(operationId = "removerRemessa", summary = "Remover processamento de remessa", description = "RemoverRemessa persistencia e arquivos de remessa")
	@Produces({ MediaType.APPLICATION_JSON, MediaType.TEXT_PLAIN })
	@Transactional
	public Response removerRemessa(@PathParam("idRemessa") Long idRemessa) throws Exception {
		log.trace("removerRemessa({})", idRemessa);
		try {
			
//			verificadorDeAmbiente.validarAmbiente();
			
			ResponsavelDTO responsavel = tokenClient.usuario();
			List<String> perfis = responsavel.getPerfis();
			if (perfis.contains(ACC_MATRIZ) == false && perfis.contains(ACC_GESTOR) == false) {
				return Response.status(Status.FORBIDDEN).entity(FORBIDDEN_MESSAGE).build();
			}	

			if (Objects.isNull(idRemessa)) {
				return Response.status(Status.BAD_REQUEST).entity("id da remessa inválido").build();
			}	
			
			Remessa remessa = obterRemessa(idRemessa);
			if (Objects.isNull(remessa)) {
				return Response.status(Status.BAD_REQUEST).entity("Remessa não localizada").build();
			}
			
			log.info("Exclusao de remessa {} realizado por {}", remessa.getId(), responsavel);
			
			String nomeArquivo = remessa.getNomeArquivo();
			File arquivo = arquivoService.verificaArquivoRemessa(arquivoProcessado + nomeArquivo);			
			if (arquivo == null || arquivo.exists() == false) {
				arquivo = arquivoService.verificaArquivoRemessa(nomeArquivo);
			}
			
			if (arquivo != null && arquivo.exists()) {
				boolean excluido = arquivo.delete();
				if (excluido == false) {
					log.error("Falha ao remover o arquivo de remessa: {}", arquivo.getName());
				}
			} else {
				log.error("Falha ao localizar o arquivo de remessa: {}", nomeArquivo);
			}
			
			processaArquivoRetorno(remessa);
			
			processaArquivoControle(remessa);

			limparBancoPorId(idRemessa);

			return Response.status(Status.OK).entity("Remessa excluída com sucesso").build();

		} catch (Exception e) {
			log.error(FALHA_PROCESSAR, e);

			return Response.status(Status.BAD_REQUEST).entity(e).build();
		}
	}

	public Remessa obterRemessa(Long idRemessa) {
		Remessa remessa = Remessa.findById(idRemessa);
		return remessa;
	}
	
	
	@PUT
	@Path("/redisponibilizarRemessa/{idRemessa}")
	@Operation(operationId = "redisponibilizarRemessa", summary = "Redisponibilizar arquivo de remessa", description = "Regerar arquivo de controle para a remessa selecionada")
	@Produces({ MediaType.APPLICATION_JSON, MediaType.TEXT_PLAIN })
	@Transactional
	public Response redisponibilizarRemessa(@PathParam("idRemessa") Long idRemessa) throws Exception {
		log.trace("redisponibilizarRemessa({})", idRemessa);
		try {
			
			ResponsavelDTO responsavel = tokenClient.usuario();
			List<String> perfis = responsavel.getPerfis();
			if (perfis.contains(ACC_MATRIZ) == false && perfis.contains(ACC_GESTOR) == false) {
				return Response.status(Status.FORBIDDEN).entity(FORBIDDEN_MESSAGE).build();
			}	

			if (Objects.isNull(idRemessa)) {
				return Response.status(Status.BAD_REQUEST).entity("id da remessa inválido").build();
			}	
			
			Remessa remessa = obterRemessa(idRemessa);
			if (Objects.isNull(remessa)) {
				return Response.status(Status.BAD_REQUEST).entity("Remessa não localizada").build();
			}
			
			log.info("Regerar arquivo de controle de remessa {} realizado por {}", remessa.getId(), responsavel);
			
			String nomeArquivo = remessa.getNomeArquivo();
			File arquivo = arquivoService.verificaArquivoRemessa(arquivoProcessado + nomeArquivo);
			if (arquivo != null && arquivo.exists()) {
				log.error("Falha ao localizar o arquivo de remessa: {}", arquivo.getName());
				return Response.status(Status.BAD_REQUEST).entity("Arquivo de Remessa não localizado").build();
			}
			
			List<Remessa> remessas = new ArrayList<>();
			remessas.add(remessa);
			String gravadorCaminho = arquivoService.obterCaminhoRetorno(remessa);
			
			Long sequence = controleService.geradorSequencial(gravadorCaminho, remessa.getTipoArquivo());
			
			String nomeArquivoControle = controleService.geradorArquivoControle(gravadorCaminho, remessa.getTipoArquivo(), sequence);
			controleService.gerarArquivoControle(remessas, gravadorCaminho, nomeArquivoControle);
			
			Date now = new Date();
			LocalDateTime dataHoraRetorno = DateTimeUtil.getLocalDateTime(now);
			
			remessa.setNomeArquivoControle(nomeArquivoControle);
			remessa.setDataHoraRetorno(dataHoraRetorno);
			remessa.persist();
			
			
			return Response.status(Status.OK).entity("Remessa redisponibilizada com sucesso").build();

		} catch (Exception e) {
			log.error(FALHA_PROCESSAR, e);

			return Response.status(Status.INTERNAL_SERVER_ERROR).entity(e).build();
		}
	}

	public void processaArquivoControle(Remessa remessa) {
		String nomeArquivoControle = remessa.getNomeArquivoControle();
		
		String gravadorCaminho = arquivoService.obterCaminhoRetorno(remessa);
		File arquivoControle = new File(gravadorCaminho + File.separator + nomeArquivoControle);

		if (Objects.nonNull(nomeArquivoControle) && arquivoControle.exists()) {
			List<Remessa> remessas = listarRemessas(nomeArquivoControle);
			boolean found = false;
			for (Remessa itemRemessa: remessas) {
				if (itemRemessa.getId() != remessa.getId())  {
					found = true;
					break;
				}
			}
			if (!found) {
				boolean excluido = arquivoControle.delete();
				if (excluido == false) {
					log.error("Falha ao remover o arquivo de controle da remessa: {}", arquivoControle.getName());
				}
			}
		}
	}

	public List<Remessa> listarRemessas(String nomeArquivoControle) {
		List<Remessa> remessas = Remessa.find("nomeArquivoControle = ?1", nomeArquivoControle).list();
		return remessas;
	}

	public void processaArquivoRetorno(Remessa remessa) {
		String gravadorCaminho = arquivoService.obterCaminhoRetorno(remessa);
		String nomeArquivoRetorno = remessa.getNomeArquivoRetorno();
		File arquivoRetorno = new File(gravadorCaminho + File.separator + nomeArquivoRetorno);
		if (arquivoRetorno.exists()) {
			boolean excluido = arquivoRetorno.delete();
			if (excluido == false) {
				log.error("Falha ao remover o arquivo de retorno da remessa: {}", arquivoRetorno.getName());
			}
		}
	}

	public void limparBanco() {
		EvolucaoSituacaoRemessa.deleteAll();
		EvolucaoSituacaoItemRemessa.deleteAll();
		OcorrenciaItemRemessa.deleteAll();
		IntegracaoItemRemessa.deleteAll();
		ItemRemessa.deleteAll();
		Remessa.deleteAll();
	}
	
	public void limparBancoPorId(long idRemessa) {
		EvolucaoSituacaoItemRemessa.delete(ITEM_REMESSA_REMESSA_ID , idRemessa);
		OcorrenciaItemRemessa.delete(ITEM_REMESSA_REMESSA_ID , idRemessa);
		IntegracaoItemRemessa.delete(ITEM_REMESSA_REMESSA_ID , idRemessa);
		ItemRemessa.delete("remessa.id" , idRemessa);
		
		EvolucaoSituacaoRemessa.delete("remessa.id" , idRemessa);
		Remessa.deleteById(idRemessa);
	}


//	public List<File> buscarRemessas(java.nio.file.Path path) {
//		log.trace("buscarRemessas({})", path);
//
//		return Stream.of(new File(path.toString()).listFiles()).filter(file -> !file.isDirectory())
//				.collect(Collectors.toList());
//	}

	@GET
	@Path("/codigoErros/{versao}")
	@Operation(operationId = "consultaCodigoErro", summary = "Consulta Codigos de Erro", description = "Retorna lista de codigos de erro para a versao solicitada")
	@Produces({ MediaType.APPLICATION_JSON, MediaType.TEXT_PLAIN })
	public Response consultaCodigoErro(@Parameter(description = "Situação atual", examples = {
			@ExampleObject(name = BeanService.VERSAO_003, value = BeanService.VERSAO_003),
			@ExampleObject(name = BeanService.VERSAO_3CX, value = BeanService.VERSAO_3CX) }) @PathParam("versao") String versao)
			throws Exception {
		log.trace("consultaCodigoErro({})", versao);
		try {

			CodigoErroDTO result = CodigoErroDTO.builder().codigos(beanService.loadErrorCodes(versao)).build();

			return Response.status(Status.OK).entity(result).build();
		} catch (UnidentifiedRecordException e) {
			return Response.status(Status.BAD_REQUEST).entity("Versao invalida")
					.header("Content-Type", MediaType.TEXT_PLAIN).build();

		} catch (Exception e) {
			log.error(FALHA_PROCESSAR, e);

			return Response.status(Status.BAD_REQUEST).entity(e).build();
		}
	}

	@GET
	@Path("/consolidado/{data}")
	@Operation(operationId = "ConsultaConsolidadosPorData", summary = "Consulta consolidado por data",
			description = "Consulta arquivos de retorno consolidado pela data de processamento")
	@Produces(MediaType.APPLICATION_JSON)
	@Transactional
	public Response consultaConsolidadosPorData(
			@Parameter(description = "Data de processamento no formato yyyy-MM-dd", example = "2026-11-18")
			@PathParam("data") String dataPesquisa) {
		log.trace("consultaConsolidadosPorData({})", dataPesquisa);

		if (!usuarioMatriz()) {
			return Response.status(Status.FORBIDDEN).entity(FORBIDDEN_MESSAGE).build();
		}

		LocalDate dataProcessamento;
		try {
			dataProcessamento = LocalDate.parse(dataPesquisa);
		} catch (DateTimeParseException | NullPointerException e) {
			return Response.status(Status.BAD_REQUEST)
					.entity("Data de processamento inválida. Formato esperado: yyyy-MM-dd").build();
		}

		List<ConsolidadoConsultaDTO> resultado =
				repositorioConsolidadoService.buscarConsolidadosPorData(dataProcessamento);
		return Response.ok(resultado).build();
	}

	@GET
	@Path("/consolidado/{id}/download")
	@Operation(operationId = "DownloadConsolidado", summary = "Download de retorno consolidado",
			description = "Baixa o arquivo de retorno consolidado selecionado")
	@Produces(MediaType.APPLICATION_OCTET_STREAM)
	@Transactional
	public Response downloadArquivoConsolidado(@PathParam("id") Long idConsolidado) {
		log.trace("downloadConsolidado({})", idConsolidado);

		if (!usuarioMatriz()) {
			return Response.status(Status.FORBIDDEN).entity(FORBIDDEN_MESSAGE).build();
		}

		if (idConsolidado == null) {
			return Response.status(Status.BAD_REQUEST).entity("ID do consolidado não informado").build();
		}

		ConsolidadoPixAutomatico consolidado = ConsolidadoPixAutomatico.findById(idConsolidado);
		if (consolidado == null) {
			return Response.status(Status.NOT_FOUND).entity(FILE_NOT_FOUND).build();
		}

		String nomeArquivo = consolidado.getNome();
		if (nomeArquivo == null || nomeArquivo.isBlank()
				|| nomeArquivo.contains("/") || nomeArquivo.contains("\\")
				|| nomeArquivo.contains("\"") || nomeArquivo.contains("\r") || nomeArquivo.contains("\n")) {
			throw SiaccException.builder().mensagem("Nome de arquivo inválido para o consolidado: {}", idConsolidado).build();
		}
		var itens = repositorioConsolidadoService.buscarItensArquivoConsolidado(idConsolidado);
		var linhas = processarConteudoArquivoRetorno.reconstruir(consolidado, itens);
		byte[] conteudo = (String.join("\n", linhas) + "\n").getBytes(Charset.defaultCharset());

		return Response.ok(conteudo)
				.header(CONTENT_DISPOSITION, ATTACH_FILE + nomeArquivo + "\"")
				.build();
	}

	private boolean usuarioMatriz() {
		ResponsavelDTO responsavel = tokenClient.usuario();
		return responsavel != null && responsavel.getPerfis() != null
				&& responsavel.getPerfis().contains(ACC_MATRIZ);
	}

}
