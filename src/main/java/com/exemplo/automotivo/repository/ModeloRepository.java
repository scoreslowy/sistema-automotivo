package com.exemplo.automotivo.repository;

import com.exemplo.automotivo.model.Modelo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ModeloRepository extends JpaRepository<Modelo, Long> {
}
