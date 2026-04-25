package com.meuprojeto.crud.service;

import com.meuprojeto.crud.model.Produto;
import com.meuprojeto.crud.repository.ProdutoRepository;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProdutoService{
    private final ProdutoRepository repository;

    public ProdutoService(ProdutoRepository repository){
        this.repository = repository;
    }

    public Produto salvar (Produto produto){
        return repository.save(produto);
    }

    public List<Produto> listar(){
        return repository.findAll();
    }

    public Produto atualizar(Long id, Produto produto){
        produto.setId(id);
        return repository.save(produto);
    }

    public void excluir(Long id){
        repository.deleteById(id);
    }
}