package com.mymoney.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.mymoney.model.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
	// Exemplo de consulta customizada
	Categoria findByNome(String nome);
}
