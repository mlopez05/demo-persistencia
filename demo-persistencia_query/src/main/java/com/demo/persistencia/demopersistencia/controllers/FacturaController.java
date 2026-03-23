package com.demo.persistencia.demopersistencia.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.persistencia.demopersistencia.dto.FacturaDTO;
import com.demo.persistencia.demopersistencia.dto.FacturaDetalleDto;
import com.demo.persistencia.demopersistencia.dto.FacturaDetalleResponseDto;
import com.demo.persistencia.demopersistencia.dto.FacturaRegistroDto;
import com.demo.persistencia.demopersistencia.dto.FacturaResponseDto;
import com.demo.persistencia.demopersistencia.services.FacturaDetalleService;
import com.demo.persistencia.demopersistencia.services.FacturaService;

import org.springframework.web.bind.annotation.CrossOrigin;

@RestController
@RequestMapping("/api/facturas")
public class FacturaController {

    @Autowired
    private FacturaService facturaService;

    @Autowired
    private FacturaDetalleService facturaDetalleService;

    @CrossOrigin(origins = "*")
    @GetMapping("/cliente/{clienteId}")
    public List<FacturaDTO> getFacturasCliente(@PathVariable Long clienteId) {
        return facturaService.getFacturasCliente(clienteId);
    }

    @PostMapping("/registrarFactura")
    public ResponseEntity<FacturaResponseDto> registraFactura(@RequestBody FacturaRegistroDto facturaDto){
        return ResponseEntity.ok(facturaService.saveFactura(facturaDto));
    }

    @PostMapping("/registroFacturaDetalle")
    public ResponseEntity<FacturaDetalleResponseDto> registraDetalleFactura(@RequestBody FacturaDetalleDto fDetalleDto){
        return ResponseEntity.ok(facturaDetalleService.saveFDetalle(fDetalleDto));
    }
}
