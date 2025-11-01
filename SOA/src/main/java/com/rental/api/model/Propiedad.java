package com.rental.api.model;

import lombok.Data;
import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Entity
@Table(name = "propiedades")
public class Propiedad {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id_propiedad;
    
    @ManyToOne
    @JoinColumn(name = "id_propietario")
    private Usuario propietario;
    
    @Enumerated(EnumType.STRING)
    private TipoPropiedad tipo;
    
    private String titulo;
    private String descripcion;
    private String direccion;
    private String ciudad;
    private String codigo_postal;
    private String pais;
    private Double latitud;
    private Double longitud;
    private Double precio_noche;
    private Integer capacidad_personas;
    private Integer numero_habitaciones;
    private Integer numero_banos;
    private Integer metros_cuadrados;
    private String comodidades;
    private String normas_casa;
    
    @Enumerated(EnumType.STRING)
    private EstadoPropiedad estado;
    
    private LocalDateTime fecha_creacion;
    private LocalDateTime fecha_actualizacion;
    
    @OneToMany(mappedBy = "propiedad")
    private List<PropiedadImagen> imagenes;
    
    @OneToMany(mappedBy = "propiedad")
    private List<Reservacion> reservaciones;
    
    @OneToMany(mappedBy = "propiedad")
    private List<Disponibilidad> disponibilidades;
}

enum TipoPropiedad {
    CASA,
    APARTAMENTO,
    HABITACION,
    VILLA
}

enum EstadoPropiedad {
    ACTIVA,
    INACTIVA,
    EN_REVISION,
    SUSPENDIDA
}