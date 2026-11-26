package com.javanfood.javanfood.domain.service;

import com.javanfood.javanfood.domain.model.FotoProduto;
import com.javanfood.javanfood.domain.model.Produto;
import com.javanfood.javanfood.domain.repository.ProdutoRepositoryRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.Optional;

@Service
@AllArgsConstructor
public class CatalogoFotoProdutoService {

    private final ProdutoRepositoryRepository produtoRepository;
    private final ProdutoService produtoService;


    @Transactional
    public FotoProduto salvar(FotoProduto fotoProduto, MultipartFile arquivo, Long produtoId, Long restauranteId) {

        Optional<FotoProduto> foto = produtoRepository.findFotoById(restauranteId, produtoId);

        Produto produto = produtoService.buscarOuFalha(produtoId, restauranteId);
        fotoProduto.setProduto(produto);
        fotoProduto.setContentType(arquivo.getContentType());
        fotoProduto.setTamanho(arquivo.getSize());
        fotoProduto.setNomeArquivo(arquivo.getOriginalFilename());

        if (foto.isPresent()) {
            produtoRepository.delete(foto.get());
            System.err.println("FOTO SUBSTITUIDA");
        }

        return produtoRepository.save(fotoProduto);
    }
}
