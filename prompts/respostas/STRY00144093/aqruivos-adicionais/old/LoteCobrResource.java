package br.gov.caixa.siacc.pix.resource;

import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.enums.SchemaType;
import org.eclipse.microprofile.openapi.annotations.media.Content;
import org.eclipse.microprofile.openapi.annotations.media.ExampleObject;
import org.eclipse.microprofile.openapi.annotations.media.Schema;
import org.eclipse.microprofile.openapi.annotations.parameters.Parameter;
import org.eclipse.microprofile.openapi.annotations.parameters.RequestBody;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponses;
import org.eclipse.microprofile.openapi.annotations.security.SecurityRequirement;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;
import org.jboss.resteasy.reactive.ResponseStatus;

import br.gov.caixa.siacc.pix.dto.ParametrosCancelamentoLoteCobrDTO;
import br.gov.caixa.siacc.pix.dto.RequisicaoConsultaLotesCobrDTO;
import br.gov.caixa.siacc.pix.dto.RequisicaoDetalhamentoLotesCobrDTO;
import br.gov.caixa.siacc.pix.dto.RequisicaoRetentativaLoteCobrDTO;
import br.gov.caixa.siacc.pix.dto.RequisisaoInclusaoLoteCobrDTO;
import br.gov.caixa.siacc.pix.dto.RespostaDetalhamentoLoteCobrDTO;
import br.gov.caixa.siacc.pix.dto.RetornoConsultaLotesCobrDTO;
import br.gov.caixa.siacc.pix.dto.RetornoLoteCobrDTO;
import br.gov.caixa.siacc.pix.exception.ProblemaException;
import br.gov.caixa.siacc.pix.service.LoteCobrService;
import br.gov.caixa.siacc.pix.suporte.client.dto.ResponsavelDTO;
import br.gov.caixa.siacc.pix.suporte.constants.Constants;
import br.gov.caixa.siacc.pix.suporte.db.entity.Convenio;
import br.gov.caixa.siacc.pix.suporte.db.entity.Remessa;
import br.gov.caixa.siacc.pix.suporte.helper.OpenAPIFilter;
import br.gov.caixa.siacc.pix.suporte.security.TokenClient;
import br.gov.caixa.siacc.pix.suporte.util.SystemProperties;
import io.quarkus.security.Authenticated;
import jakarta.inject.Inject;
import jakarta.ws.rs.BeanParam;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.HeaderParam;
import jakarta.ws.rs.PATCH;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import lombok.extern.slf4j.Slf4j;

@Tag(name = "5. API LoteCobR", description = "Cobrança Recorrente em Lote")
@Path("/lotecobr")
@Authenticated
@SecurityRequirement(name = OpenAPIFilter.SSO_SCHEMA)
@SecurityRequirement(name = OpenAPIFilter.LOGIN_SCHEMA)
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@APIResponses(value = {
		@APIResponse(responseCode = "400", description = "Requisição recebida não é válida", content = @Content(schema = @Schema(implementation = ProblemaException.class))),
		@APIResponse(responseCode = "401", description = "Não autenticado", content = @Content(schema = @Schema(implementation = ProblemaException.class))),
		@APIResponse(responseCode = "403", description = "Acesso Negado", content = @Content(schema = @Schema(implementation = ProblemaException.class))),
		@APIResponse(responseCode = "500", description = Constants.INTERNAL_SERVER_ERROR_MESSAGE),
		@APIResponse(responseCode = "503", description = Constants.INTERNAL_SERVER_ERROR_MESSAGE) })
@Slf4j
public class LoteCobrResource {

	private static final String LOTE_CRIADO = "loteCriado: {}";

	@Inject
	TokenClient tokenClient;

	@Inject
	SystemProperties systemProperties;

	@Inject
	LoteCobrService loteService;

	@POST
	@Operation(summary = "Criacao LoteCobR", description = "Criação de cobrança recorrente em lote")
	@APIResponses(value = {
			@APIResponse(responseCode = "201", description = "Lote criado com sucesso", content = @Content(schema = @Schema(implementation = RetornoLoteCobrDTO.class))) })
	@ResponseStatus(201)
	public RetornoLoteCobrDTO criar(
			@Parameter(description = "Id do convênio", example = "996") @HeaderParam("convenio") Long convenioId,
			@RequestBody(description = "Criação de cobrança recorrente em lote", required = true, content = @Content(schema = @Schema(type = SchemaType.OBJECT, implementation = RequisisaoInclusaoLoteCobrDTO.class), examples = {
					@ExampleObject(name = "Exemplo 1", ref = "/lotecobr.json#/criar") })) RequisisaoInclusaoLoteCobrDTO lote) {
		ResponsavelDTO responsavel = tokenClient.usuario();
		
		log.debug("criar({},{}, {})", convenioId, lote, responsavel);

		Convenio convenio = loteService.validarConvenio(convenioId);

		loteService.validarRequisicaoCriacao(lote);

		Remessa remessa = loteService.processarInclusaoLote(convenio, lote);
		log.debug("remessa: {}", remessa);


		RetornoLoteCobrDTO loteCriado = loteService.obterLoteParser(remessa, lote.getCobsr());

		log.debug(LOTE_CRIADO, loteCriado);

		return loteCriado;
	}

	
	@GET
	@Operation(summary = "Consulta LoteCobR", description = "Consulta de lotes de cobranças recorrentes")
	@APIResponses(value = {
			@APIResponse(responseCode = "201", description = "Lote criado com sucesso", content = @Content(schema = @Schema(implementation = RetornoConsultaLotesCobrDTO.class))) })
	@ResponseStatus(200)
	public RetornoConsultaLotesCobrDTO consultar(
			@BeanParam RequisicaoConsultaLotesCobrDTO consultarLotes
			) {
		log.debug("consultar({})", consultarLotes);
				
		loteService.validarRequisicaoConsulta(consultarLotes);
		
		
		RetornoConsultaLotesCobrDTO result = loteService.consultarLotes(consultarLotes);


		return result;
	}
	
    @GET
    @Path("/{id}")
    @Operation(summary = "Detalhamento LoteCobR", description = "Detalhamento de lotes de cobranças recorrentes")
	@APIResponses(value = {
			@APIResponse(responseCode = "200", description = "Detalhamento realizado sucesso", content = @Content(schema = @Schema(implementation = RespostaDetalhamentoLoteCobrDTO.class))) })
	@ResponseStatus(200)
    public RespostaDetalhamentoLoteCobrDTO listar(@BeanParam RequisicaoDetalhamentoLotesCobrDTO requisicao){
		
        log.debug("requisicao: {}", requisicao);
        
        loteService.validarRequisicaoDetalhamento(requisicao);
        
        Convenio convenio = loteService.validarConvenio(requisicao.getConvenioId());

        RespostaDetalhamentoLoteCobrDTO resposta = loteService.processarRequisicao(requisicao, convenio);

        log.debug("resposta: {}", resposta);

        return resposta;

    }	
	
    
	@POST
	@Path("/retentativa")
	@Operation(summary = "Retentativa LoteCobR", description = "Retentativa de cobrança recorrente em lote")
	@APIResponses(value = {
			@APIResponse(responseCode = "201", description = "Lote criado com sucesso", content = @Content(schema = @Schema(implementation = RetornoLoteCobrDTO.class))) })
	@ResponseStatus(201)
	public RetornoLoteCobrDTO retentativa(
			@Parameter(description = "Id do convênio", example = "996") @HeaderParam("convenio") Long convenioId,
			@RequestBody(description = "Retentativa de cobrança recorrente em lote", required = true, content = @Content(schema = @Schema(type = SchemaType.OBJECT, implementation = RequisicaoRetentativaLoteCobrDTO.class), examples = {
					@ExampleObject(name = "Exemplo 1", ref = "/lotecobr.json#/retentativa") })) RequisicaoRetentativaLoteCobrDTO requisicao) {
		ResponsavelDTO responsavel = tokenClient.usuario();
		
		log.debug("retentativa({},{}, {})", convenioId, requisicao, responsavel);

		Convenio convenio = loteService.validarConvenio(convenioId);

		loteService.validarRequisicaoRetentativa(requisicao);

		Remessa remessa = loteService.processarRetentativaLote(convenio, requisicao);
		log.debug("remessa: {}", remessa);

		RetornoLoteCobrDTO loteCriado = loteService.retentativaLoteParser(remessa, requisicao.getCobsr());

		log.debug(LOTE_CRIADO, loteCriado);

		return loteCriado;
	}
	
	@PATCH
	@Path("/{id}")
	@Operation(summary = "Cancelamento LoteCobR", description = "Cancelamento de cobrança recorrente em lote")
	@APIResponses(value = {
			@APIResponse(responseCode = "200", description = "Lote criado com sucesso", content = @Content(schema = @Schema(implementation = RetornoLoteCobrDTO.class))) })
	@ResponseStatus(200)
	public RetornoLoteCobrDTO cancelamento(
			@BeanParam ParametrosCancelamentoLoteCobrDTO parametros) {
		ResponsavelDTO responsavel = tokenClient.usuario();
		
		log.debug("criar({},{})", parametros, responsavel);

		loteService.validarRequisicaoCancelamento(parametros);

		Convenio convenio = loteService.validarConvenio(parametros.getConvenioId());
		
		Remessa remessa = loteService.validarLote(parametros.getLoteId(), convenio);
		
		loteService.verificarTipoLote(remessa); 
		
		remessa = loteService.processarCancelamentoLote(remessa);
		
		RetornoLoteCobrDTO loteCriado = loteService.obterLoteParser(remessa, null);

		log.debug(LOTE_CRIADO, loteCriado);

		return loteCriado;
	}	
    

}
