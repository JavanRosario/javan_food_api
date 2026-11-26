package com.javanfood.javanfood.infrastructure.repository;

import com.javanfood.javanfood.domain.model.FotoProduto;
import com.javanfood.javanfood.domain.repository.queries.ProdutoRepositoryQueries;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

@Repository
public class ProdutoRepositoryRepositoryImpl implements ProdutoRepositoryQueries {

    @PersistenceContext
    private EntityManager entityManager;

    @Transactional
    @Override
    public FotoProduto save(FotoProduto fotoProduto) {
        return entityManager.merge(fotoProduto);
    }

    @Override
    @Transactional
    public void delete(FotoProduto foto) {
        entityManager.remove(foto);
    }
}
