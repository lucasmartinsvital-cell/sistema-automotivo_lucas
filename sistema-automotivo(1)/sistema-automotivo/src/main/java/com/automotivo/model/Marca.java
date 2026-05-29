package com.automotivo.model;
import jakarta.persistence.*; import lombok.*; import java.util.*;
@Entity @Table(name="tbl_marcas") @Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Marca extends BaseEntity {
 @Column(nullable=false, unique=true, length=80) private String nome;
 @Column(name="pais_origem", length=60) private String paisOrigem;
 @OneToMany(mappedBy="marca", cascade=CascadeType.ALL) private List<Modelo> modelos = new ArrayList<>();
}
