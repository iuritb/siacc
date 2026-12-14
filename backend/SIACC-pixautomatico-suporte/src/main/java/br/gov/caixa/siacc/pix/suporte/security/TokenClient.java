package br.gov.caixa.siacc.pix.suporte.security;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import org.eclipse.microprofile.jwt.JsonWebToken;

import br.gov.caixa.siacc.pix.suporte.client.dto.ResponsavelDTO;
import br.gov.caixa.siacc.pix.suporte.enums.EnumNivelAlcada;
import br.gov.caixa.siacc.pix.suporte.enums.Environment;
import br.gov.caixa.siacc.pix.suporte.util.SystemProperties;
import io.vertx.core.http.HttpServerRequest;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.json.JsonString;
import jakarta.ws.rs.core.Context;
import lombok.extern.slf4j.Slf4j;

@RequestScoped
@Slf4j
public class TokenClient {
	
	public static final String USER_ADMIN = "cli-ser-acc-pix";	
	public static final String USER_ADMIN2 = "cli-ser-acc-pxa";
	public static final String CNPJ_CAIXA = "00360305000104";
	public static final String ACC_ADMIN = "ACC_ADMIN";

	public static final String USER_OUTRO = "cli-ser-acc";	
	public static final String CNPJ_OUTRO = "32121162000174";
	public static final String ACC_AGENCIA = "ACC_AGENCIA";
	
	
	public static final String USER_DIF = "cli-ser-gta";	
	public static final String CNPJ_DIF = "74490441000155";

	public final String DEFAULT_UNIDADE = "4111";
	
	private final String SCOPE = "scope";
	private final String ISS = "iss";
	private final String EMAIL = "email";
	private final String JTI = "jti";
	private final String USER = "preferred_username";
	private final String NAME = "name";
	private final String AZP = "azp";
	
	private final String CNPJ = "cnpj";
	private final String CLIENT_ID = "clientId";

	private final String UNIDADE = "co-unidade";

	private final String REALM_ACCESS = "realm_access";
	private final String REALM_ROLES = "roles";
	private final String SERVICE_USERNAME = "service_username";


	@Inject
	JsonWebToken token;
	
	@Inject
	SystemProperties systemProperties;
	
	@Context 
	HttpServerRequest request;
			
	private List<String> getRoles(JsonWebToken token) {
		List<String> result = new ArrayList<>();
		
		try {
			 Map<String, Collection<JsonString>> realms = token.getClaim(REALM_ACCESS);
			 
			if (Objects.isNull(realms) == false && realms.containsKey(REALM_ROLES)) {  
				Collection<JsonString> roles = (Collection<JsonString>)realms.get(REALM_ROLES);
				for (JsonString role: roles) {
					result.add(role.getString());
				}
			}
			
		} catch (Exception e) {
			log.error("Falha ao processar realms roles do token",e);
		}
		
		return result;		
	}
	
	private EnumNivelAlcada getAlcada(JsonWebToken token) {
		EnumNivelAlcada alcada = null;
		try {
			 Map<String, Collection<JsonString>> realms = token.getClaim(REALM_ACCESS);
			 
			if (Objects.isNull(realms) == false && realms.containsKey(REALM_ROLES)) {  
				Collection<JsonString> roles = (Collection<JsonString>)realms.get(REALM_ROLES);
				for (JsonString role: roles) {
					alcada = EnumNivelAlcada.fromRole(role.getString());
					if (alcada != null) break;
				}
			}
			
		} catch (Exception e) {
			log.error("Falha ao processar realms roles do token",e);
		}
		return alcada;
	}
	
	public boolean hasAuthorization() {
		return Objects.nonNull(token.getRawToken());
	}
	

	public ResponsavelDTO usuario() {

		final String usuario = token.getClaim(USER); 
		final String nome = token.getClaim(NAME);
		final String email = token.getClaim(EMAIL);
		final String entidade = token.getClaim(ISS);
		final String origem = token.getClaim(AZP);
		final String escopo = token.getClaim(SCOPE);
		final String id = token.getClaim(JTI);
		final String clientId = token.getClaim(CLIENT_ID);
		final String rawToken = token.getRawToken();
		final String serviceUsername = token.getClaim(SERVICE_USERNAME);

		
		String enderecoIp =  request.remoteAddress().hostAddress();
				
		final String forward = request.getHeader("x-forwarded-for");
		if (Objects.nonNull(forward)) {
			enderecoIp = forward;
		}

		String cnpj = token.getClaim(CNPJ);
		String unidade = token.getClaim(UNIDADE);
		
		EnumNivelAlcada alcada = getAlcada(token);
		
		List<String> roles = getRoles(token);
		
		
		if (Objects.isNull(alcada)) {
			alcada = EnumNivelAlcada.NIVEL_AGENCIA;
		}
		
		if (systemProperties.getApplicationEnvironment() == Environment.DES || systemProperties.getApplicationEnvironment() == Environment.TQS) {
			
			if (Objects.isNull(unidade)) {
				unidade = DEFAULT_UNIDADE;
			}
			
			if (Objects.isNull(cnpj)) {
				cnpj = token.getClaim(USER);
			}
			
			cnpj = processDeveloper(clientId, cnpj, roles);

			
//			if (Objects.nonNull(clientId) && clientId.startsWith(DeveloperHelper.USER_ADMIN) && cnpj.contains(DeveloperHelper.USER_ADMIN)) {
//				cnpj = developerHelper.getCNPJFake(enderecoIp);
//				roles.add(DeveloperHelper.ACC_ADMIN);
//			}			

			
			
		}

		ResponsavelDTO result = ResponsavelDTO.builder()
				.id(id)
				.cnpj(cnpj)
				.nome(nome)
				.usuario(usuario)
				.origem(origem)
				.escopo(escopo)
				.entidade(entidade)
				.email(email)
				.enderecoIp(enderecoIp)
				.unidade(unidade)
				.alcada(alcada)
				.perfis(roles)
				.rawToken(rawToken)
				.serviceUsername(serviceUsername)
				.build();

		log.trace("result: {}", result);
		return result;
	}

	private String processDeveloper(final String clientId, String cnpj, List<String> roles) {
		if (Objects.nonNull(clientId) && clientId.startsWith(USER_ADMIN) && cnpj.contains(USER_ADMIN)) {
			cnpj = CNPJ_CAIXA;
			roles.add(ACC_ADMIN);
		}
		
		if (Objects.nonNull(clientId) && clientId.startsWith(USER_ADMIN2) && cnpj.contains(USER_ADMIN2)) {
			cnpj = CNPJ_CAIXA;
			roles.add(ACC_ADMIN);
		}
		
		if (Objects.nonNull(clientId) && clientId.startsWith(USER_OUTRO) && cnpj.contains(USER_OUTRO)) {
			cnpj = CNPJ_OUTRO;
			roles.add(ACC_AGENCIA);
		}

		if (Objects.nonNull(clientId) && clientId.startsWith(USER_DIF) && cnpj.contains(USER_DIF)) {
			cnpj = CNPJ_DIF;
			roles.add(ACC_AGENCIA);
		}
		return cnpj;
	}

}
