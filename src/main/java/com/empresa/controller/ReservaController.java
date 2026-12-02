package com.empresa.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.empresa.dto.ReservaGraficoDto;
import com.empresa.entity.Reserva;
import com.empresa.service.ReservaService;
import com.empresa.util.AppSettings;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/url/reserva")
@CrossOrigin(AppSettings.URL_CROSS_ORIGIN)
@RequiredArgsConstructor
public class ReservaController {

    private final ReservaService service;

    @GetMapping
    public ResponseEntity<List<Reserva>> lista() {
        return ResponseEntity.ok(service.listaReserva());
    }

    @PostMapping
    public ResponseEntity<Reserva> registra(@RequestBody Reserva obj) {
        return ResponseEntity.ok(service.insertaActualizaReserva(obj));
    }

    @PutMapping
    public ResponseEntity<Reserva> actualiza(@RequestBody Reserva obj) {
        return ResponseEntity.ok(service.insertaActualizaReserva(obj));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> elimina(@PathVariable int id) {
        service.eliminaReserva(id);
        return ResponseEntity.ok().build();
    }

    // GET /url/reserva/consultaDinamica?cliente=carlos&estado=1   (estado -1 = todos)
    @GetMapping("/consultaDinamica")
    public ResponseEntity<List<Reserva>> consultaDinamica(
            @RequestParam(defaultValue = "") String cliente,
            @RequestParam(defaultValue = "-1") int estado) {
        return ResponseEntity.ok(service.consultaDinamica(cliente, estado));
    }

    @GetMapping("/grafico/estado")
    public ResponseEntity<List<ReservaGraficoDto>> graficoEstado() {
        return ResponseEntity.ok(service.graficoPorEstado());
    }

    @GetMapping("/grafico/mesa")
    public ResponseEntity<List<ReservaGraficoDto>> graficoMesa() {
        return ResponseEntity.ok(service.graficoPorMesa());
    }

    @GetMapping("/grafico/mes")
    public ResponseEntity<List<ReservaGraficoDto>> graficoMes() {
        return ResponseEntity.ok(service.graficoPorMes());
    }
}