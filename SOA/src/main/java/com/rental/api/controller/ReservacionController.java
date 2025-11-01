package com.rental.api.controller;

import com.rental.api.model.Reservacion;
import com.rental.api.service.ReservacionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reservaciones")
public class ReservacionController {
    @Autowired
    private ReservacionService reservacionService;
    
    @GetMapping
    public List<Reservacion> getAllReservaciones() {
        return reservacionService.findAll();
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Reservacion> getReservacionById(@PathVariable Integer id) {
        return reservacionService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/cliente/{clienteId}")
    public List<Reservacion> getReservacionesByCliente(@PathVariable Integer clienteId) {
        return reservacionService.findByClienteId(clienteId);
    }
    
    @GetMapping("/propiedad/{propiedadId}")
    public List<Reservacion> getReservacionesByPropiedad(@PathVariable Integer propiedadId) {
        return reservacionService.findByPropiedadId(propiedadId);
    }
    
    @PostMapping
    public Reservacion createReservacion(@RequestBody Reservacion reservacion) {
        return reservacionService.save(reservacion);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Reservacion> updateReservacion(@PathVariable Integer id, @RequestBody Reservacion reservacion) {
        return reservacionService.findById(id)
                .map(existingReservacion -> {
                    reservacion.setId_reservacion(id);
                    return ResponseEntity.ok(reservacionService.save(reservacion));
                })
                .orElse(ResponseEntity.notFound().build());
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReservacion(@PathVariable Integer id) {
        return reservacionService.findById(id)
                .map(reservacion -> {
                    reservacionService.deleteById(id);
                    return ResponseEntity.ok().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}