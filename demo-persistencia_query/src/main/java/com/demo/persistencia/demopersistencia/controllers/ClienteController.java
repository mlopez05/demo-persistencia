package com.demo.persistencia.demopersistencia.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.persistencia.demopersistencia.entidades.Cliente;
import com.demo.persistencia.demopersistencia.services.ClienteServicio;

@RestController
@RequestMapping("/api")
public class ClienteController {

    @Autowired
    private ClienteServicio clienteServicio;

    @PostMapping("/registrarCliente")
    public ResponseEntity<Cliente> registrarCliente(@RequestBody Cliente cliente){
        return clienteServicio.saveCliente(cliente);
    }
}
