package com.demo.persistencia.demopersistencia.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.demo.persistencia.demopersistencia.entidades.Cliente;
import com.demo.persistencia.demopersistencia.repositorio.ClienteRepositorio;

@Service
public class ClienteServicio {
    
    @Autowired
    private ClienteRepositorio clienteRepositorio;

    @SuppressWarnings("null")
    public ResponseEntity<Cliente> saveCliente(Cliente cliente){
        return ResponseEntity.ok(clienteRepositorio.save(cliente));
    }

    @SuppressWarnings("null")
    public Cliente findCliente(Long id){
        return clienteRepositorio.findById(id).orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
    }
}
