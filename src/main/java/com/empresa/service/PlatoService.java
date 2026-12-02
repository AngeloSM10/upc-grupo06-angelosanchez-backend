package com.empresa.service;

import com.empresa.entity.Plato;
import java.util.List;
import java.util.Optional;

public interface PlatoService {
    List<Plato> listaPlato();
    Plato insertaActualizaPlato(Plato obj);
    Optional<Plato> buscaPorId(int id);
    void eliminaPlato(int id);
}