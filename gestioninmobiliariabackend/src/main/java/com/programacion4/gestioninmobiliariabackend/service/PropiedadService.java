package com.programacion4.gestioninmobiliariabackend.service;

import com.programacion4.gestioninmobiliariabackend.entity.Propiedad;
import java.util.List;

public interface PropiedadService {
    Propiedad crear(Propiedad propiedad);
    List<Propiedad> listar();
    Propiedad actualizar(Long id, Propiedad propiedad);
}
