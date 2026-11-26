package com.javanfood.javanfood.domain.repository.queries;

import com.javanfood.javanfood.domain.model.FotoProduto;

public interface ProdutoRepositoryQueries {
    FotoProduto save(FotoProduto fotoProduto);

    void delete(FotoProduto foto);
}
