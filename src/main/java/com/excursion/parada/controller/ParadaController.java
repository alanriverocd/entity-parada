package com.excursion.parada.controller;

import com.excursion.parada.model.Parada;
import com.excursion.parada.service.ParadaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/paradas")
public class ParadaController {

    @Autowired
    private ParadaService service;

    @GetMapping
    public List<Parada> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Parada obtener(@PathVariable Long id) {
        return service.obtener(id);
    }

    @PostMapping
    public void guardar(@RequestBody Parada p) {
        service.guardar(p);
    }

    @PutMapping("/{id}")
    public void actualizar(@PathVariable Long id, @RequestBody Parada p) {
        p.setIdParada(id);
        service.actualizar(p);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}