package com.automotivo.dto;
import com.automotivo.enums.StatusVeiculo; import lombok.*; import java.math.BigDecimal;
@Getter @Setter public class VeiculoFiltroDTO { private Long marcaId; private Long modeloId; private BigDecimal precoMin; private BigDecimal precoMax; private Integer ano; private StatusVeiculo status; }
