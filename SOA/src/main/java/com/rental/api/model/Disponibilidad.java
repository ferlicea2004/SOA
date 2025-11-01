package com.rental.api.model;

import lombok.Data;
import javax.persistence.*;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "disponibilidad")
public class Disponibilidad {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id_disponibilidad;
    
    @ManyToOne
    @JoinColumn(name = "id_propiedad")
    private Propiedad propiedad;
    
    private LocalDateTime fecha;
    private boolean disponible;
    private Double precio_especial;
}