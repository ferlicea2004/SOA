package com.rental.api.model;

import lombok.Data;
import javax.persistence.*;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "resenas")
public class Resena {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id_resena;
    
    @OneToOne
    @JoinColumn(name = "id_reservacion")
    private Reservacion reservacion;
    
    private Integer calificacion_limpieza;
    private Integer calificacion_ubicacion;
    private Integer calificacion_comunicacion;
    private Integer calificacion_general;
    private String respuesta_propietario;
    private LocalDateTime fecha_resena;
}