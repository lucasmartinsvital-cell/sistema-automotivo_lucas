package com.automotivo.model;
import com.automotivo.enums.StatusVeiculo; import jakarta.persistence.*; import lombok.*; import java.math.BigDecimal;
@Entity @Table(name="tbl_veiculos") @Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Veiculo extends BaseEntity {
 @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="id_modelo", nullable=false) private Modelo modelo;
 @Column(nullable=false) private Integer anoFabricacao;
 @Column(nullable=false, length=50) private String cor;
 @Column(nullable=false, precision=12, scale=2) private BigDecimal preco;
 @Column(nullable=false) private Integer quilometragem = 0;
 @Enumerated(EnumType.STRING) @Column(nullable=false) private StatusVeiculo status = StatusVeiculo.DISPONIVEL;
 @Column(columnDefinition="TEXT") private String observacoes;
}
