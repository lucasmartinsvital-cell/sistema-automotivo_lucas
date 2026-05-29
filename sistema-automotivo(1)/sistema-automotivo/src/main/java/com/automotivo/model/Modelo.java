package com.automotivo.model;
import com.automotivo.enums.TipoVeiculo; import jakarta.persistence.*; import lombok.*;
@Entity @Table(name="tbl_modelos") @Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Modelo extends BaseEntity {
 @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="id_marca", nullable=false) private Marca marca;
 @Column(nullable=false, length=100) private String nome;
 @Enumerated(EnumType.STRING) @Column(nullable=false) private TipoVeiculo tipoVeiculo;
}
