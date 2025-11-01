package com.rental.api.model;

import lombok.Data;
import javax.persistence.*;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "pagos")
public class Pago {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id_pago;
    
    @OneToOne
    @JoinColumn(name = "id_reservacion")
    private Reservacion reservacion;
    
    private Double monto;
    
    @Enumerated(EnumType.STRING)
    private EstadoPago estado;
    
    private LocalDateTime fecha_pago;
    private String referencia_pago;
    private String datos_pago;
}

enum EstadoPago {
    PENDIENTE,
    COMPLETADO,
    FALLIDO,
    REEMBOLSADO
}