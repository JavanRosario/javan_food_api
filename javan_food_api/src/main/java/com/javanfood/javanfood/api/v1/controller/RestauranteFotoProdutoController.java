package com.javanfood.javanfood.api.v1.controller;

import com.javanfood.javanfood.api.v1.dto.request.FotoProdutoRequest;
import com.javanfood.javanfood.api.v1.dto.response.FotoProdutoResponse;
import com.javanfood.javanfood.api.v1.mapper.produto.FotoProdutoRequestMapper;
import com.javanfood.javanfood.api.v1.mapper.produto.FotoProdutoResponseMapper;
import com.javanfood.javanfood.domain.model.FotoProduto;
import com.javanfood.javanfood.domain.service.CatalogoFotoProdutoService;
import com.javanfood.javanfood.domain.service.ProdutoService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@RestController
@RequestMapping("/api/v1/restaurantes/{restauranteId}/produtos/{produtoId}/foto")
@AllArgsConstructor
public class RestauranteFotoProdutoController {

    private final ProdutoService produtoService;
    private final CatalogoFotoProdutoService catalogoFotoProdutoService;
    private final FotoProdutoResponseMapper fotoProdutoResponseMapper;
    private final FotoProdutoRequestMapper fotoProdutoRequestMapper;

    @PutMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public FotoProdutoResponse atualizarFoto(@PathVariable Long restauranteId, @PathVariable Long produtoId
            , @ModelAttribute @Valid FotoProdutoRequest fotoProdutoRequest) throws IOException {

        FotoProduto fotoProduto = fotoProdutoRequestMapper.toEntity(fotoProdutoRequest);

        return fotoProdutoResponseMapper.toDto(catalogoFotoProdutoService.salvar(
                fotoProduto, fotoProdutoRequest.getMultipartFile(), produtoId, restauranteId)
        );

    }
}
