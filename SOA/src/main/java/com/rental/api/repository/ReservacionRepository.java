package com.rental.api.repository;

import com.rental.api.model.Reservacion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReservacionRepository extends JpaRepository<Reservacion, Integer> {
    List<Reservacion> findByClienteId(Integer clienteId);
    List<Reservacion> findByPropiedadId(Integer propiedadId);
}