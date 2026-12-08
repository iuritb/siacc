package br.gov.caixa.siacc.pix.service;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.eclipse.microprofile.config.inject.ConfigProperty;

import br.gov.caixa.siacc.pix.suporte.db.entity.Remessa;
import br.gov.caixa.siacc.pix.suporte.db.entity.TipoArquivoRemessa;
import br.gov.caixa.siacc.pix.suporte.exception.SiaccException;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.core.Response.Status;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;

@ApplicationScoped
@Slf4j
@Getter
public class ArquivoService {
	
    @ConfigProperty(name = "SIACC.BATCH.REMESSA.GERADOR.CAMINHO.CNAB750")
    @Getter
    public String caminhoRemessa750;

    @ConfigProperty(name = "SIACC.BATCH.REMESSA.GERADOR.CAMINHO.CNAB150")
    public String caminhoRemessa150;
        
    @ConfigProperty(name = "SIACC.BATCH.REMESSA.MANUAL.CAMINHO.CNAB750")
    @Getter
    public String caminhoRemessaManual750;

    @ConfigProperty(name = "SIACC.BATCH.REMESSA.MANUAL.CAMINHO.CNAB150")
    public String caminhoRemessaManual150;
    

    @ConfigProperty(name = "SIACC.BATCH.REMESSA.GERADOR.RETORNO.CNAB750")
    public String caminhoRetorno750;    

    @ConfigProperty(name = "SIACC.BATCH.REMESSA.GERADOR.RETORNO.CNAB150")
    public String caminhoRetorno150;
    
    
    @ConfigProperty(name = "SIACC.BATCH.REMESSA.MANUAL.RETORNO.CNAB750")
    public String caminhoRetornoManual750;    

    @ConfigProperty(name = "SIACC.BATCH.REMESSA.MANUAL.RETORNO.CNAB150")
    public String caminhoRetornoManual150;
    
	
    @ConfigProperty(name = "SIACC.BATCH.REMESSA.GERADOR.COPIADO.CNAB750")
    public String caminhoCopiado750;    

    @ConfigProperty(name = "SIACC.BATCH.REMESSA.GERADOR.COPIADO.CNAB150")
    public String caminhoCopiado150;
    
    @ConfigProperty(name = "SIACC.BATCH.REMESSA.MANUAL.COPIADO.CNAB750")
    public String caminhoCopiadoManual750;    

    @ConfigProperty(name = "SIACC.BATCH.REMESSA.MANUAL.COPIADO.CNAB150")
    public String caminhoCopiadoManual150;        
    
    
    
    @ConfigProperty(name = "SIACC.BATCH.REMESSA.GERADOR.CARREGADO")
    public String arquivoProcessado;
    
    public String obterCaminhoRemessa(Remessa remessa) {
    	if (remessa.getTipoArquivo().getId() == TipoArquivoRemessa.CNAB_750.getId()) {
    		return caminhoRemessa750;
    	} else {
    		return caminhoRemessa150;
    	}
    }
    
    public String obterCaminhoRetorno(Remessa remessa) {
    	if (remessa.getTipoArquivo().getId() == TipoArquivoRemessa.CNAB_750.getId()) {
    		return caminhoRetorno750;
    	} else {
    		return caminhoRetorno150;
    	}
    }
    
    public String obterCaminhoCopiado(Remessa remessa) {
    	if (remessa.getTipoArquivo().getId() == TipoArquivoRemessa.CNAB_750.getId()) {
    		return caminhoCopiado750;
    	} else {
    		return caminhoCopiado150;
    	}
    }
    
    public void verificaCaminhoRemessa() {
		verificaCaminho(caminhoRemessa750);
		verificaCaminho(caminhoRemessa150);
    }

    public void verificaCaminhoRetorno() {
		verificaCaminho(caminhoRetorno750);
		verificaCaminho(caminhoRetorno150);
		
		verificaCaminho(caminhoRetornoManual750);
		verificaCaminho(caminhoRetornoManual150);		
    }

    public void verificaCaminhoCopiado() {
		verificaCaminho(caminhoCopiado750);
		verificaCaminho(caminhoCopiado150);
		
		verificaCaminho(caminhoCopiadoManual750);
		verificaCaminho(caminhoCopiadoManual150);
		
    }

    
    public File verificaCaminho(String caminho) {
		File destino = new File(caminho);
		if (destino.exists() == false || destino.isDirectory() == false) {
			throw SiaccException.builder().status(Status.BAD_REQUEST).mensagem("Pasta  localizada: {}", caminho).build();
		}
		return destino;
    }
    
    public File verificaArquivoRemessa(String nomeArquivo) {
		File arquivo = new File(caminhoRemessa750 + File.separator  + nomeArquivo);
		if (arquivo.exists()) return arquivo;
		
		arquivo = new File(caminhoRemessa150 + File.separator  + nomeArquivo);
		if (arquivo.exists()) return arquivo;

		arquivo = new File(caminhoRemessaManual750 + File.separator  + nomeArquivo);
		if (arquivo.exists()) return arquivo;

		arquivo = new File(caminhoRemessaManual150 + File.separator  + nomeArquivo);
		if (arquivo.exists()) return arquivo;
		
		return null;
    }
    
    public File verificaArquivoRetorno(String nomeArquivo) {
		File arquivo = new File(caminhoRetorno750 + File.separator  + nomeArquivo);
		if (arquivo.exists()) return arquivo;
		
		arquivo = new File(caminhoRetorno150 + File.separator  + nomeArquivo);
		if (arquivo.exists()) return arquivo;
		
		arquivo = new File(caminhoRetornoManual750 + File.separator  + nomeArquivo);
		if (arquivo.exists()) return arquivo;

		arquivo = new File(caminhoRetornoManual150 + File.separator  + nomeArquivo);
		if (arquivo.exists()) return arquivo;
		
		return null;
    }

    public File verificaArquivoCopiado(String nomeArquivo) {
		File arquivo = new File(caminhoCopiado750 + File.separator  + nomeArquivo);
		if (arquivo.exists()) return arquivo;
				
		arquivo = new File(caminhoCopiado150 + File.separator  + nomeArquivo);
		if (arquivo.exists()) return arquivo;

		arquivo = new File(caminhoCopiadoManual750 + File.separator  + nomeArquivo);
		if (arquivo.exists()) return arquivo;

		arquivo = new File(caminhoCopiadoManual150 + File.separator  + nomeArquivo);
		if (arquivo.exists()) return arquivo;
		
		return null;
    }
    
    public void removerArquivosRemessa() {
    	removerArquivos(caminhoRemessa750);
    	removerArquivos(caminhoRemessa150);
    }

    public void removerArquivosRetorno() {
    	removerArquivos(caminhoRetorno750);
    	removerArquivos(caminhoRetorno150);
    }

    
    public void removerArquivos(String caminho) {
		java.nio.file.Path pathGerador = Paths.get(caminho);
		List<File> geradorRemessas = buscarRemessas(pathGerador);
		for (File remessa : geradorRemessas) {

			boolean result = remessa.delete();
			if (result == false)
				throw SiaccException.builder().status(Status.INTERNAL_SERVER_ERROR)
						.mensagem("Falha ao remover o arquivo " + remessa.getName()).build();

		}    
    }
    
	public List<File> buscarRemessas(java.nio.file.Path path) {
		log.trace("buscarRemessas({})", path);

		return Stream.of(new File(path.toString()).listFiles()).filter(file -> !file.isDirectory())
				.collect(Collectors.toList());
	}

    public File verificaArquivoRetornoConsolidado(String nomeArquivo, TipoArquivoRemessa tipoArquivo) {
        if (nomeArquivo == null || nomeArquivo.isBlank() || tipoArquivo == null || tipoArquivo.getId() == null) {
            return null;
        }

        String[] caminhos;
        if (TipoArquivoRemessa.CNAB_750 != null
                && tipoArquivo.getId().equals(TipoArquivoRemessa.CNAB_750.getId())) {
            caminhos = new String[] { caminhoRetorno750, caminhoRetornoManual750 };
        } else if (TipoArquivoRemessa.CNAB_150 != null
                && tipoArquivo.getId().equals(TipoArquivoRemessa.CNAB_150.getId())) {
            caminhos = new String[] { caminhoRetorno150, caminhoRetornoManual150 };
        } else {
            return null;
        }

        Path nome = Paths.get(nomeArquivo);
        if (nome.isAbsolute() || nome.getNameCount() != 1) {
            return null;
        }

        for (String caminho : caminhos) {
            Path diretorio = Paths.get(caminho).toAbsolutePath().normalize();
            Path arquivo = diretorio.resolve(nome).normalize();
            if (arquivo.startsWith(diretorio) && Files.isRegularFile(arquivo)) {
                return arquivo.toFile();
            }
        }

        return null;
    }
}
