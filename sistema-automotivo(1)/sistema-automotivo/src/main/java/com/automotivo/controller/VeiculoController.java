package com.automotivo.controller;
import com.automotivo.dto.*; import com.automotivo.enums.StatusVeiculo; import com.automotivo.model.Veiculo; import com.automotivo.service.VeiculoService; import jakarta.validation.Valid; import lombok.RequiredArgsConstructor; import org.springframework.data.domain.*; import org.springframework.http.*; import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/veiculos") @RequiredArgsConstructor public class VeiculoController {
 private final VeiculoService service;
 @GetMapping public ResponseEntity<Page<Veiculo>> listar(@ModelAttribute VeiculoFiltroDTO filtro, Pageable pageable){ return ResponseEntity.ok(service.buscarComFiltros(filtro, pageable)); }
 @GetMapping("/{id}") public Veiculo buscar(@PathVariable Long id){ return service.buscarPorId(id); }
 @PostMapping public ResponseEntity<Veiculo> cadastrar(@Valid @RequestBody VeiculoDTO dto){ return ResponseEntity.status(201).body(service.cadastrar(dto)); }
 @PutMapping("/{id}") public Veiculo atualizar(@PathVariable Long id, @Valid @RequestBody VeiculoDTO dto){ return service.atualizar(id,dto); }
 @PatchMapping("/{id}/status") public Veiculo atualizarStatus(@PathVariable Long id, @RequestParam StatusVeiculo status){ return service.atualizarStatus(id,status); }
 @DeleteMapping("/{id}") public ResponseEntity<Void> remover(@PathVariable Long id){ service.remover(id); return ResponseEntity.noContent().build(); }
}
