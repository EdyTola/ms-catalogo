package com.example.ms_catalogo.service;

import com.example.ms_catalogo.entity.Producto;
import com.example.ms_catalogo.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository repository;

    public List<Producto> listar() {
        return repository.findAll();
    }

    public Producto guardar(Producto producto) {
        return repository.save(producto);
    }

    public Producto actualizar(Producto producto) {
        return repository.save(producto);
    }

    public void eliminarPorId(Integer id) {
        repository.deleteById(id);
    }

    public Producto listarPorId(Integer id) {
        return repository.findById(id).orElse(null);
    }
}
