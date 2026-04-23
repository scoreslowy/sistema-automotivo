package com.exemplo.automotivo.repository;

import com.exemplo.automotivo.model.StatusVeiculo;
import com.exemplo.automotivo.model.Veiculo;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VeiculoRepository extends JpaRepository<Veiculo, Long> {

    List<Veiculo> findByMarcaNomeContainingIgnoreCase(String marca);

    List<Veiculo> findByModeloNomeContainingIgnoreCase(String modelo);

    List<Veiculo> findByAnoFabricacao(Integer anoFabricacao);

    List<Veiculo> findByStatus(StatusVeiculo status);

    List<Veiculo> findByPrecoLessThanEqual(BigDecimal preco);
}
