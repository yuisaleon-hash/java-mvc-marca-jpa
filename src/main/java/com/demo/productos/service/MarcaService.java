package com.demo.productos.service;

import com.demo.productos.model.Marca;
import com.demo.productos.repository.MarcaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MarcaService {

    @Autowired
    private MarcaRepository marcaRepository;

    public List<Marca> listarTodos() {
        return marcaRepository.findAll();
    }

    public Optional<Marca> buscarPorId(Long id) {
        return marcaRepository.findById(id);
    }

    public Marca guardar(Marca marca) {
        return marcaRepository.save(marca);
    }

    public Marca actualizar(Long id, Marca marcaActualizada) {
        return marcaRepository.findById(id).map(marca -> {
            marca.setNombre(marcaActualizada.getNombre());
            marca.setPrecio(marcaActualizada.getPrecio());
            return marcaRepository.save(marca);
        }).orElseThrow(() -> new RuntimeException("Marca no encontrada con id: " + id));
    }

    public void eliminar(Long id) {
        marcaRepository.deleteById(id);
    }
}