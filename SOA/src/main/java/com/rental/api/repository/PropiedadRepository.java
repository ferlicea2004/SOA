package com.rental.api.repository;

import com.rental.api.model.Propiedad;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PropiedadRepository extends JpaRepository<Propiedad, Integer> {
    List<Propiedad> findByPropietarioId(Integer propietarioId);
    List<Propiedad> findByCiudad(String ciudad);
}