package br.gov.caixa.siacc.pix.domain.model;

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
import lombok.extern.slf4j.Slf4j;

@Entity
@Table(name = "ACCTBA11_TIPO_ARQUIVO_REMESSA")
@EqualsAndHashCode(callSuper = false)
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Slf4j
public class TipoArquivoRemessa extends PanacheEntityBase {

    @Id
    @Column(name = "NU_TIPO_ARQUIVO_REMESSA")
    private Integer id;

    @Column(name = "NO_TIPO_ARQUIVO_REMESSA", length = 15, nullable = false)
    private String nome;
}
