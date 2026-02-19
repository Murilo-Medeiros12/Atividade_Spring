package com.projBiblioteca.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projBiblioteca.entity.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

}
