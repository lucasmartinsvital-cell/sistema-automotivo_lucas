package com.automotivo.repository;
import com.automotivo.model.Modelo; import org.springframework.data.jpa.repository.JpaRepository; import java.util.*;
public interface ModeloRepository extends JpaRepository<Modelo, Long> { List<Modelo> findByMarca_Id(Long marcaId); }
