package com.automotivo.model;
import jakarta.persistence.*; import lombok.*; import org.hibernate.annotations.CreationTimestamp; import java.time.LocalDateTime;
@MappedSuperclass @Getter @Setter
public abstract class BaseEntity {
 @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
 @CreationTimestamp @Column(name="data_cadastro", updatable=false) private LocalDateTime dataCadastro;
 @Column(nullable=false) private Boolean ativo = true;
}
