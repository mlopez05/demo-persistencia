package com.demo.persistencia.demopersistencia.services;

import java.math.BigDecimal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.persistencia.demopersistencia.dto.FacturaDetalleDto;
import com.demo.persistencia.demopersistencia.dto.FacturaDetalleResponseDto;
import com.demo.persistencia.demopersistencia.entidades.DetalleFactura;
import com.demo.persistencia.demopersistencia.entidades.Factura;
import com.demo.persistencia.demopersistencia.entidades.Producto;
import com.demo.persistencia.demopersistencia.repositorio.FacturaDetalleRepositorio;

@Service
public class FacturaDetalleService {

    @Autowired
    private FacturaDetalleRepositorio facturaDetalleRepositorio;

    @Autowired
    private FacturaService facturaService;

    @Autowired
    private ProductoService productoService;

    public FacturaDetalleResponseDto saveFDetalle(FacturaDetalleDto detalleDto){

        System.out.println(detalleDto.getFacturaId());
        System.out.println(detalleDto.getProductoId());

        Long facturaId = detalleDto.getFacturaId();
        Long productoId = detalleDto.getProductoId();

        Factura facturaEncontrada = facturaService.findFactura(facturaId);
        Producto productoEncontrado = productoService.findProducto(productoId);

        DetalleFactura detalleFacturaRegistro = new DetalleFactura();

        detalleFacturaRegistro.setFactura(facturaEncontrada);
        detalleFacturaRegistro.setProducto(productoEncontrado);
        detalleFacturaRegistro.setCantidad(detalleDto.getCantidad());
        detalleFacturaRegistro.setPrecioUnitario(productoEncontrado.getPrecio());

        DetalleFactura facturaGuardada = facturaDetalleRepositorio.save(detalleFacturaRegistro);

        FacturaDetalleResponseDto fDetalleResponse = new FacturaDetalleResponseDto();
        
        fDetalleResponse.setFacturaDetalleId(facturaGuardada.getDetalleId());
        fDetalleResponse.setFacturaId(facturaGuardada.getFactura().getFacturaId());
        fDetalleResponse.setProdoctoId(facturaGuardada.getProducto().getProductoId());
        fDetalleResponse.setNombreProducto(facturaGuardada.getProducto().getNombre());
        fDetalleResponse.setCantidad(facturaGuardada.getCantidad());
        fDetalleResponse.setPrecio(facturaGuardada.getPrecioUnitario());
        BigDecimal total = facturaGuardada.getPrecioUnitario().multiply(BigDecimal.valueOf(facturaGuardada.getCantidad()));
        fDetalleResponse.setTotal(total);
        
        return fDetalleResponse;
    }
}   
