package com.automotivo.repository;
import com.automotivo.enums.StatusVeiculo; import com.automotivo.model.Veiculo; import org.springframework.data.jpa.repository.*; import org.springframework.data.jpa.domain.Specification; import org.springframework.data.domain.*; import java.util.*;
public interface VeiculoRepository extends JpaRepository<Veiculo, Long>, JpaSpecificationExecutor<Veiculo> { List<Veiculo> findByStatus(StatusVeiculo status); List<Veiculo> findByModelo_Marca_Id(Long idMarca); Page<Veiculo> findAll(Specification<Veiculo> spec, Pageable pageable); }
