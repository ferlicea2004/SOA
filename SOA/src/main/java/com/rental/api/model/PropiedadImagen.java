package com.rental.api.model;

import lombok.Data;
import javax.persistence.*;

@Data
@Entity
@Table(name = "propiedad_imagenes")
public class PropiedadImagen {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id_imagen;
    
    @ManyToOne
    @JoinColumn(name = "id_propiedad")
    private Propiedad propiedad;
    
    private String url_imagen;
    private boolean es_principal;
    private Integer orden;
}