package com.rental.api.service;

import com.rental.api.model.Propiedad;
import com.rental.api.repository.PropiedadRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PropiedadService {
    @Autowired
    private PropiedadRepository propiedadRepository;
    
    public List<Propiedad> findAll() {
        return propiedadRepository.findAll();
    }
    
    public Optional<Propiedad> findById(Integer id) {
        return propiedadRepository.findById(id);
    }
    
    public Propiedad save(Propiedad propiedad) {
        return propiedadRepository.save(propiedad);
    }
    
    public void deleteById(Integer id) {
        propiedadRepository.deleteById(id);
    }
    
    public List<Propiedad> findByPropietarioId(Integer propietarioId) {
        return propiedadRepository.findByPropietarioId(propietarioId);
    }
    
    public List<Propiedad> findByCiudad(String ciudad) {
        return propiedadRepository.findByCiudad(ciudad);
    }
}