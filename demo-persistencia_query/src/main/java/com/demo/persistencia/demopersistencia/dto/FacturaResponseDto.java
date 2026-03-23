package com.demo.persistencia.demopersistencia.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FacturaResponseDto {

    private Long facturaId;
    private LocalDate fechaFactura;
    private Long clienteId;
    private String nombreCliente;
    private BigDecimal total;
}
