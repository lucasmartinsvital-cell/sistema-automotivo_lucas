package com.automotivo.controller;
import com.automotivo.dto.ModeloDTO; import com.automotivo.model.Modelo; import com.automotivo.service.ModeloService; import jakarta.validation.Valid; import lombok.RequiredArgsConstructor; import org.springframework.http.*; import org.springframework.web.bind.annotation.*; import java.util.*;
@RestController @RequestMapping("/api/modelos") @RequiredArgsConstructor public class ModeloController {
 private final ModeloService service;
 @GetMapping public List<Modelo> listar(@RequestParam(required=false) Long marcaId){return service.listar(marcaId);}
 @PostMapping public ResponseEntity<Modelo> cadastrar(@Valid @RequestBody ModeloDTO dto){return ResponseEntity.status(201).body(service.cadastrar(dto));}
}
