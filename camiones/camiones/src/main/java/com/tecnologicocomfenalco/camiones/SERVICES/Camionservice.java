package com.tecnologicocomfenalco.camiones.SERVICES;

import com.tecnologicocomfenalco.camiones.MODEL.DTO.camionDTO;

import java.util.List;

public interface Camionservice {
    void crear(camionDTO camion);
    List<camionDTO> findAll();
}
