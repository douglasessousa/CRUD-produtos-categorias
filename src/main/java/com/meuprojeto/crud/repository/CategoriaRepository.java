package com.meuprojeto.crud.repository;

import com.meuprojeto.crud.model.Categoria;     
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface CategoriaRepository extends JpaRepository<Categoria, Long>{
    Optional<Categoria> findByNome(String nome);
}