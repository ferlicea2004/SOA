package com.rental.api.model;

import lombok.Data;
import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Entity
@Table(name = "reservaciones")
public class Reservacion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id_reservacion;
    
    @ManyToOne
    @JoinColumn(name = "id_propiedad")
    private Propiedad propiedad;
    
    @ManyToOne
    @JoinColumn(name = "id_cliente")
    private Usuario cliente;
    
    private LocalDateTime fecha_entrada;
    private LocalDateTime fecha_salida;
    private Integer numero_huespedes;
    private Double precio_total;
    
    @Enumerated(EnumType.STRING)
    private EstadoReservacion estado;
    
    private LocalDateTime fecha_reservacion;
    private String nota;
    private String codigo_reserva;
    private LocalDateTime fecha_checkin;
    private LocalDateTime fecha_checkout;
    
    @OneToMany(mappedBy = "reservacion")
    private List<Mensaje> mensajes;
    
    @OneToOne(mappedBy = "reservacion")
    private Pago pago;
    
    @OneToOne(mappedBy = "reservacion")
    private Resena resena;
}

enum EstadoReservacion {
    PENDIENTE,
    CONFIRMADA,
    CANCELADA,
    COMPLETADA,
    EN_CURSO
}