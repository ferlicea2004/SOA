package com.rental.api.model;

import lombok.Data;
import javax.persistence.*;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "mensajes")
public class Mensaje {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id_mensaje;
    
    @ManyToOne
    @JoinColumn(name = "id_remitente")
    private Usuario remitente;
    
    @ManyToOne
    @JoinColumn(name = "id_destinatario")
    private Usuario destinatario;
    
    @ManyToOne
    @JoinColumn(name = "id_reservacion")
    private Reservacion reservacion;
    
    private String asunto;
    private String contenido;
    private boolean leido;
    private LocalDateTime fecha_envio;
}