package com.mymoney.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mymoney.model.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
	Usuario findByEmail(String email);
}