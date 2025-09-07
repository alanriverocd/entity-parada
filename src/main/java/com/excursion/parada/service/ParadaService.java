package com.excursion.parada.service;

import com.excursion.parada.model.Parada;
import com.excursion.parada.repository.ParadaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ParadaService {

    @Autowired
    private ParadaRepository repo;

    public List<Parada> listar() {
        return repo.findAll();
    }

    public Parada obtener(Long id) {
        return repo.findById(id);
    }

    public void guardar(Parada p) {
        repo.save(p);
    }

    public void actualizar(Parada p) {
        repo.update(p);
    }

    public void eliminar(Long id) {
        repo.delete(id);
    }
}