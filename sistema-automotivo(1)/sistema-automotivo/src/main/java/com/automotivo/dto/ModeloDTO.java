package com.automotivo.dto;
import com.automotivo.enums.TipoVeiculo; import jakarta.validation.constraints.*; import lombok.*;
@Getter @Setter public class ModeloDTO { @NotNull private Long idMarca; @NotBlank private String nome; @NotNull private TipoVeiculo tipoVeiculo; }
