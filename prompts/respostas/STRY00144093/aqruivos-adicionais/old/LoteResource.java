package br.gov.caixa.siacc.pix.resource;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Objects;

import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.security.SecurityRequirement;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;

import br.gov.caixa.siacc.pix.service.BeanService;
import br.gov.caixa.siacc.pix.service.ControleService;
import br.gov.caixa.siacc.pix.suporte.client.dto.ResponsavelDTO;
import br.gov.caixa.siacc.pix.suporte.db.entity.EvolucaoSituacaoItemRemessa;
import br.gov.caixa.siacc.pix.suporte.db.entity.EvolucaoSituacaoRemessa;
import br.gov.caixa.siacc.pix.suporte.db.entity.IntegracaoItemRemessa;
import br.gov.caixa.siacc.pix.suporte.db.entity.ItemRemessa;
import br.gov.caixa.siacc.pix.suporte.db.entity.OcorrenciaItemRemessa;
import br.gov.caixa.siacc.pix.suporte.db.entity.Remessa;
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
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.Response.Status;
import lombok.extern.slf4j.Slf4j;

@Tag(name = "6. API Consulta", description = "Consulta de Lotes")
@Path("/consulta")
@Authenticated
//@PermitAll
@SecurityRequirement(name = OpenAPIFilter.SSO_SCHEMA)
@SecurityRequirement(name = OpenAPIFilter.LOGIN_SCHEMA)
@Slf4j
public class LoteResource {

	private static final String ITEM_LOTE_ID = "itemRemessa.remessa.id";

	private static final String FALHA_PROCESSAR = "Falha ao processar requisicao";

	private static final String ITEMLOTEID = "itemLoteId";
	
	private static final String ACC_MATRIZ = "ACC_MATRIZ";
	private static final String ACC_GESTOR = "ACC_GESTOR";
		
	private static final String FORBIDDEN_MESSAGE = "O usuário não possui o perfil necessário para uso deste recurso";

	SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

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

	@GET
	@Path("/lote/{data}")
	@Operation(operationId = "Lote", summary = "Consulta Lote", description = "Executa consultas de lote por data")
	@Produces({ MediaType.APPLICATION_JSON, MediaType.TEXT_PLAIN })
	@Transactional
	public Response lote(@PathParam("data") String dataPesquisa) throws Exception {
		log.trace("lote({})", dataPesquisa);
		try {
			Date dataInicio = sdf.parse(dataPesquisa);
			Date dataFim = DateTimeUtil.plusDay(dataInicio);

			String sql = "SELECT r.id as id, r.tipoArquivo.id as tipoArquivo, r.convenio as convenio, r.apelido as nome, r.situacao as situacao, "
					+ "to_char(r.dataHoraEntrada, 'YYYY-MM-DD HH24:MI:SS') as dataHoraEntrada, "
					+ "to_char(r.dataHoraSituacao, 'YYYY-MM-DD HH24:MI:SS') as dataHoraSituacao, "
					+ "r.nomeArquivoRetorno as nomeArquivoRetorno, "
					+ "r.nomeArquivoControle as nomeArquivoControle, "
					+ "to_char(r.dataHoraRetorno, 'YYYY-MM-DD HH24:MI:SS') as dataHoraRetorno, "
					+ "r.sequencial as sequencial, "
					+ "ta.nome as tipoRemessa "
					+ "FROM Remessa r "
					+ "INNER JOIN TipoArquivoRemessa ta ON ta.id = r.tipoArquivo.id " 
					+ "WHERE r.dataHoraEntrada >= :dtInicio "
					+ "AND r.dataHoraEntrada < :dtFim "
					+ "AND (r.tipoArquivo.id = 3 or r.tipoArquivo.id = 4) " //Trazer apenas tipos Lote.
					+ "ORDER BY r.dataHoraEntrada";

			
			TypedQuery<Tuple> query = executarQuery(sql, Tuple.class);			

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

	public TypedQuery<Tuple> executarQuery(String sql, Class<Tuple> clazz) {
		return Panache.getEntityManager().createQuery(sql, clazz);
	}

	@GET
	@Path("/lote/{data}/{convenioId}")
	@Operation(operationId = "Lote", summary = "Consulta Lote por Convênio", description = "Executa consultas de lote por data e convênio")
	@Produces({ MediaType.APPLICATION_JSON, MediaType.TEXT_PLAIN })
	@Transactional
	public Response loteConvenio(@PathParam("data") String dataPesquisa, @PathParam("convenioId") Long convenioId)
			throws Exception {
		log.trace("loteConvenio({})", dataPesquisa);
		try {
			Date dataInicio = sdf.parse(dataPesquisa);
			Date dataFim = DateTimeUtil.plusDay(dataInicio);

			if (Objects.isNull(convenioId))
				throw SiaccException.builder().mensagem("convenio informado não é válido").build();

			String sql = "SELECT r.id as id, r.convenio as convenio, r.apelido as nome, r.situacao as situacao, "
					+ "to_char(r.dataHoraEntrada, 'YYYY-MM-DD HH24:MI:SS') as dataHoraEntrada, "
					+ "to_char(r.dataHoraSituacao, 'YYYY-MM-DD HH24:MI:SS') as dataHoraSituacao, "
					+ "r.nomeArquivoRetorno as nomeArquivoRetorno, "
					+ "to_char(r.dataHoraRetorno, 'YYYY-MM-DD HH24:MI:SS') as dataHoraRetorno " + "FROM Remessa r "
					+ "WHERE r.convenio = :convenio AND " + "r.dataHoraEntrada >= :dtInicio "
					+ "AND r.dataHoraEntrada < :dtFim "
					+ "AND (r.tipoArquivo.id = 3 or r.tipoArquivo.id = 4) " //Trazer apenas tipos LOTE.
					+ "ORDER BY r.dataHoraEntrada";

			TypedQuery<Tuple> query = executarQuery(sql, Tuple.class);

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
	@Path("/itemLote/{loteId}")
	@Operation(operationId = "ItemLote", summary = "Consulta Item Lote", description = "Executa detalhamento de lote por id")
	@Produces({ MediaType.APPLICATION_JSON, MediaType.TEXT_PLAIN })
	@Transactional
	public Response itemLote(@PathParam("loteId") Long loteId) throws Exception {
		log.trace("itemLote({})", loteId);
		try {

			String sql = "SELECT ir.id as id, ir.nome as nome, ir.remessa.id as remessa, ir.metodo as metodo, ir.tipo as tipo, ir.situacao as situacao, "
					+ "iir.interacao as interacao, "
					+ "to_char(ir.dataHoraSituacao, 'YYYY-MM-DD HH24:MI:SS') as dataHoraSituacao, " // ir.conteudoRequisicao as conteudoRequisicao, "
					+ "ir.dadosRequisicao as dadosRequisicao, ir.conteudoRetorno as dadosRetorno, ir.caminho as caminho, "
					+ " ir.dependencia as dependencia " + "FROM ItemRemessa ir " + "LEFT JOIN "
					+ "(SELECT iir.itemRemessa.id as id, count(iir.itemRemessa.id) as interacao from IntegracaoItemRemessa iir GROUP BY iir.itemRemessa.id) iir "
					+ "ON iir.id = ir.id " + "WHERE ir.remessa.id = :loteId " + "ORDER BY ir.ordem";

			TypedQuery<Tuple> query = executarQuery(sql, Tuple.class);

			query.setParameter("loteId", loteId);

			List<Tuple> list = query.getResultList();

			ArrayNode result = TupleUtil.getData(list);
			return Response.status(Status.OK).entity(result).build();

		} catch (Exception e) {
			log.error(FALHA_PROCESSAR, e);

			return Response.status(Status.BAD_REQUEST).entity(e).build();
		}
	}

	@GET
	@Path("/detalheItemLote/{itemLoteId}")
	@Operation(operationId = "detalheItemLote", summary = "Detalhamento Integração Item Lote", description = "Executa detalhamento de item de lote por id")
	@Produces({ MediaType.APPLICATION_JSON, MediaType.TEXT_PLAIN })
	@Transactional
	public Response detalheItemLote(@PathParam(ITEMLOTEID) Long itemLoteId) throws Exception {
		log.trace("detalheItemLote({})", itemLoteId);
		try {

			String sql = "SELECT ir.itemRemessa.id as id, ir.interacao as interacao, "
					+ "ir.codigoRetorno as codigoRetorno, ir.conteudoRetorno as conteudoRetorno, ir.conteudoRequisicao as conteudoRequisicao, "
					+ "to_char(ir.dataHoraProcessamento, 'YYYY-MM-DD HH24:MI:SS') as dataHoraProcessamento "
					+ "FROM IntegracaoItemRemessa ir WHERE ir.itemRemessa.id = :itemLoteId "
					+ "ORDER BY ir.itemRemessa.id, ir.interacao";

			TypedQuery<Tuple> query = executarQuery(sql, Tuple.class);

			query.setParameter(ITEMLOTEID, itemLoteId);

			List<Tuple> list = query.getResultList();

			ArrayNode result = TupleUtil.getData(list);
			return Response.status(Status.OK).entity(result).build();

		} catch (Exception e) {
			log.error(FALHA_PROCESSAR, e);

			return Response.status(Status.BAD_REQUEST).entity(e).build();
		}
	}

	@GET
	@Path("/situacoesItemLote/{itemLoteId}")
	@Operation(operationId = "situacoesItemLote", summary = "Histórico de situaçòes Item Lote", description = "Apresenta o histõrico do item de lote por id")
	@Produces({ MediaType.APPLICATION_JSON, MediaType.TEXT_PLAIN })
	@Transactional
	public Response situacoesItemLote(@PathParam(ITEMLOTEID) Long itemLoteId) throws Exception {
		log.trace("situacoesItemLote({})", itemLoteId);
		try {

			String sql = "SELECT TO_CHAR(ir.dataHoraSituacao, 'YYYY-MM-DD HH24:MI:SS') as dataHora, sir.nome as situacao "
					+ "FROM EvolucaoSituacaoItemRemessa ir " + "JOIN SituacaoItemRemessa sir ON sir.id = ir.situacao "
					+ "WHERE ir.itemRemessa.id = :itemLoteId ORDER BY ir.dataHoraSituacao";

			TypedQuery<Tuple> query = executarQuery(sql, Tuple.class);

			query.setParameter(ITEMLOTEID, itemLoteId);

			List<Tuple> list = query.getResultList();

			ArrayNode result = TupleUtil.getData(list);
			return Response.status(Status.OK).entity(result).build();

		} catch (Exception e) {
			log.error(FALHA_PROCESSAR, e);

			return Response.status(Status.BAD_REQUEST).entity(e).build();
		}
	}

	@GET
	@Path("/ocorrenciasItemLote/{itemLoteId}")
	@Operation(operationId = "ocorrenciasItemLote", summary = "Ocorrências de validação do Item Lote", description = "Apresenta as ocorrências de item de lote por id")
	@Produces({ MediaType.APPLICATION_JSON, MediaType.TEXT_PLAIN })
	@Transactional
	public Response ocorrenciasItemLote(@PathParam(ITEMLOTEID) Long itemLoteId) throws Exception {
		log.trace("ocorrenciasItemLote({})", itemLoteId);
		try {

			String sql = "SELECT ir.nuOcorrencia as id, ir.codigoRetorno as codigoRetorno, ir.descricaoRetorno as valor "
					+ "FROM OcorrenciaItemRemessa ir WHERE ir.itemRemessa.id = :itemLoteId ORDER BY ir.nuOcorrencia";

			TypedQuery<Tuple> query = executarQuery(sql, Tuple.class);

			query.setParameter(ITEMLOTEID, itemLoteId);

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
	@Path("/removerLote/{idLote}")
	@Operation(operationId = "removerLote", summary = "Remover processamento de lote", description = "RemoverLote persistencia e arquivos de lote")
	@Produces({ MediaType.APPLICATION_JSON, MediaType.TEXT_PLAIN })
	@Transactional
	public Response removerLote(@PathParam("idLote") Long idLote) throws Exception {
		log.trace("removerLote({})", idLote);
		try {
			
//			verificadorDeAmbiente.validarAmbiente();
			
			ResponsavelDTO responsavel = tokenClient.usuario();
			List<String> perfis = responsavel.getPerfis();
			if (perfis.contains(ACC_MATRIZ) == false && perfis.contains(ACC_GESTOR) == false) {
				return Response.status(Status.FORBIDDEN).entity(FORBIDDEN_MESSAGE).build();
			}	

			if (Objects.isNull(idLote)) {
				return Response.status(Status.BAD_REQUEST).entity("id do lote inválido").build();
			}	
			
			Remessa remessa = obterLote(idLote);
			if (Objects.isNull(remessa)) {
				return Response.status(Status.BAD_REQUEST).entity("Lote não localizada").build();
			}
			
			log.info("Exclusao de lote {} realizado por {}", remessa.getId(), responsavel);
			

			limparBancoPorId(idLote);

			return Response.status(Status.OK).entity("Lote excluída com sucesso").build();

		} catch (Exception e) {
			log.error(FALHA_PROCESSAR, e);

			return Response.status(Status.BAD_REQUEST).entity(e).build();
		}
	}

	public Remessa obterLote(Long idRemessa) {
		Remessa remessa = Remessa.findById(idRemessa);
		return remessa;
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
		EvolucaoSituacaoItemRemessa.delete(ITEM_LOTE_ID , idRemessa);
		OcorrenciaItemRemessa.delete(ITEM_LOTE_ID , idRemessa);
		IntegracaoItemRemessa.delete(ITEM_LOTE_ID , idRemessa);
		ItemRemessa.delete("remessa.id" , idRemessa);
		
		EvolucaoSituacaoRemessa.delete("remessa.id" , idRemessa);
		Remessa.deleteById(idRemessa);
	}



}
