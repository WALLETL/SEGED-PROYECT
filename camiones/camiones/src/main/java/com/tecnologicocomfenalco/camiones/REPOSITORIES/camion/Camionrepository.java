package com.tecnologicocomfenalco.camiones.REPOSITORIES.camion;

import com.tecnologicocomfenalco.camiones.CamionesApplication;
import org.springframework.data.repository.ListCrudRepository;

import java.util.Optional;

public interface Camionrepository extends ListCrudRepository<CamionesApplication,Integer> {
    Optional<CamionesApplication> findByplaca(String Placa);
}
