package com.automotivo.controller;
import com.automotivo.dto.MarcaDTO; import com.automotivo.model.Marca; import com.automotivo.service.MarcaService; import jakarta.validation.Valid; import lombok.RequiredArgsConstructor; import org.springframework.http.*; import org.springframework.web.bind.annotation.*; import java.util.*;
@RestController @RequestMapping("/api/marcas") @RequiredArgsConstructor public class MarcaController {
 private final MarcaService service;
 @GetMapping public List<Marca> listar(){return service.listar();}
 @GetMapping("/{id}") public Marca buscar(@PathVariable Long id){return service.buscar(id);}
 @PostMapping public ResponseEntity<Marca> cadastrar(@Valid @RequestBody MarcaDTO dto){return ResponseEntity.status(201).body(service.cadastrar(dto));}
}
