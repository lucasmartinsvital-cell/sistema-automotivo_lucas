package com.automotivo.spec;
import com.automotivo.dto.VeiculoFiltroDTO; import com.automotivo.model.Veiculo; import org.springframework.data.jpa.domain.Specification;
public class VeiculoSpec {
 public static Specification<Veiculo> comFiltros(VeiculoFiltroDTO f) {
  return (root, query, cb) -> {
   var p = cb.conjunction();
   if (f.getMarcaId()!=null) p = cb.and(p, cb.equal(root.get("modelo").get("marca").get("id"), f.getMarcaId()));
   if (f.getModeloId()!=null) p = cb.and(p, cb.equal(root.get("modelo").get("id"), f.getModeloId()));
   if (f.getStatus()!=null) p = cb.and(p, cb.equal(root.get("status"), f.getStatus()));
   if (f.getAno()!=null) p = cb.and(p, cb.equal(root.get("anoFabricacao"), f.getAno()));
   if (f.getPrecoMin()!=null) p = cb.and(p, cb.greaterThanOrEqualTo(root.get("preco"), f.getPrecoMin()));
   if (f.getPrecoMax()!=null) p = cb.and(p, cb.lessThanOrEqualTo(root.get("preco"), f.getPrecoMax()));
   return p;
  };
 }
}
