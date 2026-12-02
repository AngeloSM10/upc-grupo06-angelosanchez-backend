package com.empresa.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.empresa.entity.Plato;
import com.empresa.service.PlatoService;

import com.empresa.util.AppSettings;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/url/plato")
@CrossOrigin(AppSettings.URL_CROSS_ORIGIN)
@RequiredArgsConstructor
public class PlatoController {


    private final PlatoService service;

    @GetMapping
    public ResponseEntity<List<Plato>> lista() {
        return ResponseEntity.ok(service.listaPlato());
    }

    @PostMapping
    public ResponseEntity<Plato> registra(@RequestBody Plato obj) {
        return ResponseEntity.ok(service.insertaActualizaPlato(obj));
    }

    @PutMapping
    public ResponseEntity<Plato> actualiza(@RequestBody Plato obj) {
        return ResponseEntity.ok(service.insertaActualizaPlato(obj));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> elimina(@PathVariable int id) {
        service.eliminaPlato(id);
        return ResponseEntity.ok().build();
    }
}