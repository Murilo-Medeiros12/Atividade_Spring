package com.projBiblioteca.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projBiblioteca.entity.Livro;

public interface LivroRepository extends JpaRepository<Livro, Long> {

}
