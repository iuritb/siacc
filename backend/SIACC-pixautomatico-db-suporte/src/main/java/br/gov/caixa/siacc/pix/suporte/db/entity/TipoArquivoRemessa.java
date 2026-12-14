package br.gov.caixa.siacc.pix.suporte.db.entity;

import java.util.Objects;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.extern.jackson.Jacksonized;
import lombok.extern.slf4j.Slf4j;

@Entity
@Table(name = "ACCTBA11_TIPO_ARQUIVO_REMESSA")
@Data
@EqualsAndHashCode(callSuper = false)
@Builder
@Jacksonized
@AllArgsConstructor
@NoArgsConstructor
@Slf4j
public class TipoArquivoRemessa extends PanacheEntityBase {

    @Id
    @Column(name = "NU_TIPO_ARQUIVO_REMESSA")
    private Integer id;

    @Column(name = "NO_TIPO_ARQUIVO_REMESSA", length = 15, nullable = false)
    private String nome;

    public static TipoArquivoRemessa CNAB_750;
    public static TipoArquivoRemessa CNAB_150;
    
    public static TipoArquivoRemessa LOTECOBR_INCLUSAO;
    public static TipoArquivoRemessa LOTECOBR_RETENTATIVA;

    public static TipoArquivoRemessa inicializaTabela(int id, String nome) {
        TipoArquivoRemessa result = TipoArquivoRemessa.findById(id); //NOSONAR
        if (Objects.isNull(result)) {
            result = TipoArquivoRemessa.builder().id(id).nome(nome).build();
            result.persist();
            log.error("ATENCAO!!!! Tabela TipoArquivoRemessa inicializada com registro {} - {}", id, nome);
        }
        return result;
    }

}
