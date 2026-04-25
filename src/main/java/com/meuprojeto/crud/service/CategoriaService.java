package com.meuprojeto.crud.service;

import com.meuprojeto.crud.model.Categoria;
import com.meuprojeto.crud.repository.CategoriaRepository;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CategoriaService{

    private final CategoriaRepository repository;

    public CategoriaService(CategoriaRepository repository){
        this.repository = repository;
    }

    public Categoria salvar(Categoria categoria){
        repository.findByNome(categoria.getNome())
            .ifPresent(c -> {
                throw new RuntimeException("Categoria já existe");
            });

        return repository.save(categoria);
    }

    public List<Categoria> listar(){
        return repository.findAll();
    }

    public Categoria atualizar (Long id, Categoria categoria){
        categoria.setId(id);
        return repository.save(categoria);
    }

    public void excluir (Long id){
        repository.deleteById(id);
    }
}