package com.automotivo.service;
import com.automotivo.dto.ModeloDTO; import com.automotivo.model.*; import com.automotivo.repository.*; import jakarta.persistence.EntityNotFoundException; import lombok.RequiredArgsConstructor; import org.springframework.stereotype.Service; import java.util.*;
@Service @RequiredArgsConstructor public class ModeloService {
 private final ModeloRepository repo; private final MarcaRepository marcaRepo;
 public List<Modelo> listar(Long marcaId){return marcaId==null?repo.findAll():repo.findByMarca_Id(marcaId);} 
 public Modelo cadastrar(ModeloDTO dto){Marca marca=marcaRepo.findById(dto.getIdMarca()).orElseThrow(() -> new EntityNotFoundException("Marca nao encontrada")); Modelo m=new Modelo(); m.setMarca(marca); m.setNome(dto.getNome()); m.setTipoVeiculo(dto.getTipoVeiculo()); return repo.save(m);} }
