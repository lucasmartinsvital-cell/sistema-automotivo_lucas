package com.automotivo.service;
import com.automotivo.dto.*; import com.automotivo.enums.StatusVeiculo; import com.automotivo.model.*; import com.automotivo.repository.*; import com.automotivo.spec.VeiculoSpec; import jakarta.persistence.EntityNotFoundException; import lombok.RequiredArgsConstructor; import org.springframework.data.domain.*; import org.springframework.stereotype.Service;
@Service @RequiredArgsConstructor public class VeiculoService {
 private final VeiculoRepository veiculoRepository; private final ModeloRepository modeloRepository;
 public Page<Veiculo> buscarComFiltros(VeiculoFiltroDTO filtro, Pageable pg){ return veiculoRepository.findAll(VeiculoSpec.comFiltros(filtro), pg); }
 public Veiculo buscarPorId(Long id){ return veiculoRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Veiculo nao encontrado")); }
 public Veiculo cadastrar(VeiculoDTO dto){ Veiculo v=new Veiculo(); preencher(v,dto); return veiculoRepository.save(v); }
 public Veiculo atualizar(Long id, VeiculoDTO dto){ Veiculo v=buscarPorId(id); preencher(v,dto); return veiculoRepository.save(v); }
 public Veiculo atualizarStatus(Long id, StatusVeiculo status){ Veiculo v=buscarPorId(id); v.setStatus(status); return veiculoRepository.save(v); }
 public void remover(Long id){ Veiculo v=buscarPorId(id); v.setStatus(StatusVeiculo.DESCONTINUADO); veiculoRepository.save(v); }
 private void preencher(Veiculo v, VeiculoDTO dto){ Modelo modelo=modeloRepository.findById(dto.getIdModelo()).orElseThrow(() -> new EntityNotFoundException("Modelo nao encontrado")); v.setModelo(modelo); v.setAnoFabricacao(dto.getAnoFabricacao()); v.setCor(dto.getCor()); v.setPreco(dto.getPreco()); v.setQuilometragem(dto.getQuilometragem()); v.setObservacoes(dto.getObservacoes()); if(dto.getStatus()!=null) v.setStatus(dto.getStatus()); }
}
