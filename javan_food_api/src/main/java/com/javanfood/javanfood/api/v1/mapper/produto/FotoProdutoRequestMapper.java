package com.javanfood.javanfood.api.v1.mapper.produto;


import com.javanfood.javanfood.api.v1.dto.request.FotoProdutoRequest;
import com.javanfood.javanfood.domain.model.FotoProduto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface FotoProdutoRequestMapper {


    FotoProduto toEntity(FotoProdutoRequest fotoProdutoRequest);
}
