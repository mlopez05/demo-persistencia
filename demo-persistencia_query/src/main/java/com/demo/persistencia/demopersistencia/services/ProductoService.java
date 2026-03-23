package com.demo.persistencia.demopersistencia.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.persistencia.demopersistencia.entidades.Producto;
import com.demo.persistencia.demopersistencia.repositorio.ProductoRepositorio;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepositorio productoRepositorio;

    public Producto findProducto(Long id){
        return productoRepositorio.findById(id).orElseThrow(() -> new RuntimeException("Producto no encontrado"));
    }
}
