package org.example.service;


import org.example.model.Produto;
import org.example.repository.Produtorepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProdutoService{

    @Autowired
    private Produtorepository produtorepository;

    public List<Produto> findAll(){
        return produtorepository.findAll();
    }

    public Optional <Produto> findById(Long id){
        return produtorepository.findById(id);

    }

    public Produto save(Produto produto){
        return produtorepository.save(produto);
    }
    public Produto update(Long id, Produto produtoAtualizado){
        Optional<Produto> produtoExistente = produtorepository.findById(id);

        if (produtoExistente.isPresent()){
            Produto produto = produtoExistente.get();
            produto.setNome(produtoAtualizado.getNome());
            produto.setPreco(produtoAtualizado.getPreco());
            produto.setQuantidade(produtoAtualizado.getQuantidade());
            return produtorepository.save(produto);
        }
        return null;
    }
    public void delete (Long id){
        produtorepository.deleteById(id);
    }
}
