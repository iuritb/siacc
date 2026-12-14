package br.gov.caixa.siacc.pix.suporte.client.dto;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.List;
import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.annotation.JsonProperty;

import br.gov.caixa.siacc.pix.suporte.enums.EnumNivelAlcada;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@Builder
@JsonInclude(Include.NON_NULL)
public class ResponsavelDTO extends BasicDTO  {

	@JsonProperty("id")
	private String id;
	
	@JsonProperty("cnpj")
	private String cnpj;
	
	@JsonProperty("nome")
	private String nome;
	
	@JsonProperty("usuario")
	private String usuario;	

	@JsonProperty("origem")
	private String origem;

	@JsonProperty("escopo")
	private String escopo;
	
	@JsonProperty("entidade")
	private String entidade;
	
	@JsonProperty("email")
	private String email;

	@JsonProperty("enderecoIp")
	private String enderecoIp;

	@JsonProperty("unidade")
	private String unidade;

	@JsonProperty("rawToken")
	private String rawToken;

	@JsonProperty("serviceUsername")
	private String serviceUsername;
	
	@JsonProperty("perfis")
	private List<String> perfis;

	@JsonProperty("alcada")
	private EnumNivelAlcada alcada;

	//Usado para processos automaticos
	public static ResponsavelDTO getUnattended(){
		String id = UUID.randomUUID().toString();
		String responsavel = "BATCH";
        String hostname = null;
        try {
            hostname = InetAddress.getLocalHost().getHostAddress();
        } catch (UnknownHostException e) {
            hostname = "0.0.0.0";
        }
        return ResponsavelDTO.builder().id(id).usuario(responsavel).nome(responsavel).enderecoIp(hostname).build();
	}
	
	//Usado para processos demandado por usuários não identificados
	public static ResponsavelDTO getAnonymous() throws UnknownHostException {
		String id = UUID.randomUUID().toString();
		String anonimo = "ANONIMO";
		String hostname = null;
		try {
			hostname = InetAddress.getLocalHost().getHostAddress();
		} catch (UnknownHostException e) {
			hostname = "0.0.0.0";
		}
		return ResponsavelDTO.builder().id(id).usuario(anonimo).nome(anonimo).enderecoIp(hostname).build();
	}
	
}
