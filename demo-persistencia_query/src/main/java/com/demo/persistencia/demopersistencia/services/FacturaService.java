package com.demo.persistencia.demopersistencia.services;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.persistencia.demopersistencia.dto.FacturaDTO;
import com.demo.persistencia.demopersistencia.dto.FacturaRegistroDto;
import com.demo.persistencia.demopersistencia.dto.FacturaResponseDto;
import com.demo.persistencia.demopersistencia.entidades.Cliente;
import com.demo.persistencia.demopersistencia.entidades.Factura;
import com.demo.persistencia.demopersistencia.repositorio.FacturaCustomRepository;

@Service
public class FacturaService {

    @Autowired
    private FacturaCustomRepository facturaRepository;

    @Autowired
    private ClienteServicio clienteServicio;

    public List<FacturaDTO> getFacturasCliente(Long clienteId) {
        
        List<Object[]> results = facturaRepository.getFacturasCliente(clienteId);

        List<FacturaDTO> facturas = new ArrayList<>();

        for (Object[] row : results) {
            FacturaDTO facturaDTO = new FacturaDTO();
            facturaDTO.setFacturaId((Long) row[0]);
            facturaDTO.setFechaFactura((LocalDate) row[1]);
            facturaDTO.setNombreCliente((String) row[2]);
            facturaDTO.setTotal((BigDecimal) row[3]);
            facturaDTO.setCantidadProducto((int) row[4]);
            facturaDTO.setPrecioUnitario((BigDecimal) row[5]);
            facturas.add(facturaDTO);
        }

        return facturas;
    }
    
    public FacturaResponseDto saveFactura(FacturaRegistroDto facturaDto){

        Long idCliente = facturaDto.getClienteId();

        Cliente clienteRequest = clienteServicio.findCliente(idCliente);

        Factura factura = new Factura();

        factura.setFechaFactura(facturaDto.getFechaFactura());
        factura.setCliente(clienteRequest);
        factura.setTotal(facturaDto.getTotal());

        Factura facturaGuardada = facturaRepository.save(factura);

        FacturaResponseDto fResponseDto = new FacturaResponseDto();

        fResponseDto.setFacturaId(facturaGuardada.getFacturaId());
        fResponseDto.setFechaFactura(facturaGuardada.getFechaFactura());
        fResponseDto.setClienteId(facturaGuardada.getCliente().getClienteId());
        fResponseDto.setNombreCliente(facturaGuardada.getCliente().getNombre());
        fResponseDto.setTotal(facturaGuardada.getTotal());

        return fResponseDto;
    }

    public Factura findFactura(Long id){
        return facturaRepository.findById(id).orElseThrow(() -> new RuntimeException("Factura no encontrada"));
    }

}
