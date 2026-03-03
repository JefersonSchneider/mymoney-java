package com.mymoney.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.mymoney.model.Categoria;
import com.mymoney.repository.CategoriaRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class CategoriaService {

	private final CategoriaRepository categoriaRepository;

	public CategoriaService(CategoriaRepository categoriaRepository) {
		this.categoriaRepository = categoriaRepository;
	}

	public Categoria salvar(Categoria categoria) {
		return categoriaRepository.save(categoria);
	}

	public List<Categoria> listarTodos() {
		return categoriaRepository.findAll();
	}

	public Categoria buscarPorId(Long id) {
		return categoriaRepository.findById(id)
				.orElseThrow(() -> new EntityNotFoundException("Categoria com ID " + id + " não encontrado"));
	}

	public void deletar(Long id) {
		categoriaRepository.deleteById(id);
	}
}
