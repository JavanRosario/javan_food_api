package com.javanfood.javanfood.domain.model.jasperPojo;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@AllArgsConstructor
@Data
public class VendaDiariaPojo {
    private Long restauranteId;
    private Date data;
    private Long totalVendas;
    private BigDecimal totalFaturamento;
}
