package com.javanfood.javanfood.api.v1.dto.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Date;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VendaDiariaResponse {

    private Long restauranteId;

    @JsonFormat(pattern = "dd/MM/yyyy")
    private Date data;

    private Long totalVendas;
    private BigDecimal totalFaturado;

}
