package com.empresa.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.empresa.dto.ReservaGraficoDto;
import com.empresa.entity.Reserva;
import com.empresa.repository.ReservaRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ReservaServiceImpl implements ReservaService {

    private final ReservaRepository repository;

    @Override
    public List<Reserva> listaReserva() { return repository.findAll(); }

    @Override
    public Reserva insertaActualizaReserva(Reserva obj) { return repository.save(obj); }

    @Override
    public Optional<Reserva> buscaPorId(int id) { return repository.findById(id); }

    @Override
    public void eliminaReserva(int id) { repository.deleteById(id); }

    @Override
    public List<Reserva> consultaDinamica(String cliente, int estado) {
        String c = cliente == null ? "" : cliente.trim();
        return repository.consultaDinamica(c, estado);
    }

    @Override
    public List<ReservaGraficoDto> graficoPorEstado() {
        return repository.graficoPorEstado().stream()
                .map(f -> new ReservaGraficoDto(String.valueOf(f[0]), num(f[1]), num(f[2])))
                .toList();
    }

    @Override
    public List<ReservaGraficoDto> graficoPorMesa() {
        return repository.graficoPorMesa().stream()
                .map(f -> new ReservaGraficoDto(String.valueOf(f[0]), num(f[1]), num(f[2])))
                .toList();
    }

    @Override
    public List<ReservaGraficoDto> graficoPorMes() {
        return repository.graficoPorMes().stream()
                .map(f -> new ReservaGraficoDto(
                        String.format("%04d-%02d", num(f[0]), num(f[1])), num(f[2]), num(f[3])))
                .toList();
    }

    // COUNT/SUM/YEAR/MONTH llegan como Long o Integer según la BD
    private static long num(Object o) {
        return o == null ? 0L : ((Number) o).longValue();
    }
}