package com.meuprojeto.crud.controller;

import com.meuprojeto.crud.service.CategoriaService;
import com.meuprojeto.crud.model.Categoria;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/categorias")
public class CategoriaController {
    private final CategoriaService service;

    public CategoriaController(CategoriaService service){
        this.service = service;
    }

    @PostMapping
    public Categoria criar(@RequestBody Categoria categoria){
        return service.salvar(categoria);
    }

    @GetMapping
    public List<Categoria> listar(){
        return service.listar();
    }

    @PutMapping("/{id}")
    public Categoria atualizar(@PathVariable Long id, @RequestBody Categoria categoria){
        return service.atualizar(id, categoria);
    }

    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id){
        service.excluir(id);
    }
}    