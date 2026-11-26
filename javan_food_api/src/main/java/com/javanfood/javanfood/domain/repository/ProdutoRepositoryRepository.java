package com.javanfood.javanfood.domain.repository;

import com.javanfood.javanfood.domain.model.FotoProduto;
import com.javanfood.javanfood.domain.model.Produto;
import com.javanfood.javanfood.domain.model.Restaurante;
import com.javanfood.javanfood.domain.repository.queries.ProdutoRepositoryQueries;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProdutoRepositoryRepository extends JpaRepository<Produto, Long>, ProdutoRepositoryQueries {

    @Query("from Produto p where p.ativo = true  and p.restaurante = :restaurante")
    List<Produto> findAtivosByRestaurante(Restaurante restaurante);

    @Query("from Produto p where p.ativo = false and p.restaurante = :restaurante")
    List<Produto> findInativosByRestaurante(Restaurante restaurante);

    @Query("select f from FotoProduto f join f.produto p where p.restaurante.id = :restauranteId and f.produto.id= :produtoId")
    Optional<FotoProduto> findFotoById(Long restauranteId, Long produtoId);
}
