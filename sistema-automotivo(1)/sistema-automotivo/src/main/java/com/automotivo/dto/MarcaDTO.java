package com.automotivo.dto;
import jakarta.validation.constraints.NotBlank; import lombok.*;
@Getter @Setter public class MarcaDTO { @NotBlank private String nome; private String paisOrigem; }
