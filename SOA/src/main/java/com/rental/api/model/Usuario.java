package com.rental.api.model;

import lombok.Data;
import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Entity
@Table(name = "usuarios")
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id_usuario;
    
    @Enumerated(EnumType.STRING)
    private TipoUsuario tipo;
    
    private String nombre;
    private String apellido;
    private String email;
    private String telefono;
    private LocalDateTime fecha_nacimiento;
    private String documento_identidad;
    private String direccion;
    private LocalDateTime fecha_registro;
    
    @Enumerated(EnumType.STRING)
    private EstadoUsuario estado;
    
    private String contrasena_hash;
    private LocalDateTime ultimo_login;
    
    @OneToMany(mappedBy = "propietario")
    private List<Propiedad> propiedades;
    
    @OneToMany(mappedBy = "cliente")
    private List<Reservacion> reservaciones;
}

enum TipoUsuario {
    PROPIETARIO,
    CLIENTE,
    ADMIN
}

enum EstadoUsuario {
    ACTIVO,
    INACTIVO,
    SUSPENDIDO
}