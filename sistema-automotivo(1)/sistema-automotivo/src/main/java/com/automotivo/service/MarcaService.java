package com.automotivo.service;
import com.automotivo.dto.MarcaDTO; import com.automotivo.model.Marca; import com.automotivo.repository.MarcaRepository; import jakarta.persistence.EntityNotFoundException; import lombok.RequiredArgsConstructor; import org.springframework.stereotype.Service; import java.util.*;
@Service @RequiredArgsConstructor public class MarcaService {
 private final MarcaRepository repo;
 public List<Marca> listar(){return repo.findAll();}
 public Marca buscar(Long id){return repo.findById(id).orElseThrow(() -> new EntityNotFoundException("Marca nao encontrada"));}
 public Marca cadastrar(MarcaDTO dto){Marca m=new Marca(); m.setNome(dto.getNome()); m.setPaisOrigem(dto.getPaisOrigem()); return repo.save(m);} }
