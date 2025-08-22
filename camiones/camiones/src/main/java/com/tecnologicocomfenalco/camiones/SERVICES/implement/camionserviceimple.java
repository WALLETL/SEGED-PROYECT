package com.tecnologicocomfenalco.camiones.SERVICES.implement;

import com.tecnologicocomfenalco.camiones.MODEL.DTO.camionDTO;
import com.tecnologicocomfenalco.camiones.REPOSITORIES.camion.Camionrepository;
import com.tecnologicocomfenalco.camiones.SERVICES.Camionservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class camionserviceimple  implements Camionservice {

    @Autowired
    private Camionrepository camionrepository;


    @Override
    public void crear(camionDTO camion) {

    }
    @Override
    public List<camionDTO> findAll() {
        return List.of();
    }
}
