package br.gov.caixa.siacc.pix.dto;

import org.eclipse.microprofile.openapi.annotations.enums.SchemaType;
import org.eclipse.microprofile.openapi.annotations.media.Schema;
import org.jboss.resteasy.reactive.RestForm;
import org.jboss.resteasy.reactive.multipart.FileUpload;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Slf4j
public class ArquivoRemessaDTO {
	
    @JsonProperty("conteudo")
    @RestForm("conteudo")
    @Schema(implementation = UploadItemSchema.class)
    private FileUpload conteudo;    
    
    @Schema(type = SchemaType.STRING, format = "binary")
    public static class UploadItemSchema { }
    
}
