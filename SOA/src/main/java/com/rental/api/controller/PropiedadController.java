package com.rental.api.controller;

import com.rental.api.model.Propiedad;
import com.rental.api.service.PropiedadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/propiedades")
public class PropiedadController {
    @Autowired
    private PropiedadService propiedadService;
    
    @GetMapping
    public List<Propiedad> getAllPropiedades() {
        return propiedadService.findAll();
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Propiedad> getPropiedadById(@PathVariable Integer id) {
        return propiedadService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/propietario/{propietarioId}")
    public List<Propiedad> getPropiedadesByPropietario(@PathVariable Integer propietarioId) {
        return propiedadService.findByPropietarioId(propietarioId);
    }
    
    @GetMapping("/ciudad/{ciudad}")
    public List<Propiedad> getPropiedadesByCiudad(@PathVariable String ciudad) {
        return propiedadService.findByCiudad(ciudad);
    }
    
    @PostMapping
    public Propiedad createPropiedad(@RequestBody Propiedad propiedad) {
        return propiedadService.save(propiedad);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Propiedad> updatePropiedad(@PathVariable Integer id, @RequestBody Propiedad propiedad) {
        return propiedadService.findById(id)
                .map(existingPropiedad -> {
                    propiedad.setId_propiedad(id);
                    return ResponseEntity.ok(propiedadService.save(propiedad));
                })
                .orElse(ResponseEntity.notFound().build());
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePropiedad(@PathVariable Integer id) {
        return propiedadService.findById(id)
                .map(propiedad -> {
                    propiedadService.deleteById(id);
                    return ResponseEntity.ok().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}