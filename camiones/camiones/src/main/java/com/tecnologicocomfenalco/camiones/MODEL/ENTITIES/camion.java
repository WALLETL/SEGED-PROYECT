package com.tecnologicocomfenalco.camiones.MODEL.ENTITIES;

import jakarta.persistence.*;

@Table(name ="camiones")
@Entity
public class camion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    public String getPlacas() {
        return placas;
    }

    public void setPlacas(String placas) {
        this.placas = placas;
    }

    @Column(name="placa")
    private String placas;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }
}


