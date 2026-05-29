package com.automotivo.dto;
import com.automotivo.enums.StatusVeiculo; import jakarta.validation.constraints.*; import lombok.*; import java.math.BigDecimal;
@Getter @Setter public class VeiculoDTO {
 @NotNull private Long idModelo; @NotNull @Min(1900) private Integer anoFabricacao; @NotBlank private String cor;
 @NotNull @Positive private BigDecimal preco; @NotNull @Min(0) private Integer quilometragem;
 private StatusVeiculo status; private String observacoes;
}
