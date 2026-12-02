package com.empresa.service;

import java.util.List;
import java.util.Optional;

import com.empresa.dto.ReservaGraficoDto;
import com.empresa.entity.Reserva;

public interface ReservaService {
    List<Reserva> listaReserva();
    Reserva insertaActualizaReserva(Reserva obj);
    Optional<Reserva> buscaPorId(int id);
    void eliminaReserva(int id);

    List<Reserva> consultaDinamica(String cliente, int estado);

    List<ReservaGraficoDto> graficoPorEstado();
    List<ReservaGraficoDto> graficoPorMesa();
    List<ReservaGraficoDto> graficoPorMes();
}