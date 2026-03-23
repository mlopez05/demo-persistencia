package com.demo.persistencia.demopersistencia.dto;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FacturaDetalleResponseDto {

    private Long facturaDetalleId;
    private Long facturaId;
    private Long prodoctoId;
    private String nombreProducto;
    private int cantidad;
    private BigDecimal precio;
    private BigDecimal total;
}
