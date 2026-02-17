package com.mymoney.controller;

import java.util.List;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mymoney.model.Categoria;
import com.mymoney.service.CategoriaService;

@RestController
@RequestMapping("/categorias")
public class CategoriaController {

	private final CategoriaService categoriaService;

	public CategoriaController(CategoriaService categoriaService) {
		this.categoriaService = categoriaService;
	}

	@PostMapping
	public Categoria criar(@RequestBody Categoria categoria) {
		return categoriaService.salvar(categoria);
	}

	@GetMapping
	public List<Categoria> Listar() {
		return categoriaService.listarTodos();
	}
    
	@GetMapping("/{id}")
	public Categoria buscarPorId(@PathVariable Long id) {
		return categoriaService.buscarPorId(id);
	}

	@PutMapping("/{id}")
	public Categoria alterarCategoria(@PathVariable Long id, @RequestBody @Validated Categoria categoria) {
		categoria.setId(id); // garante que o ID da URL seja usado
		return categoriaService.salvar(categoria);
	}

	@DeleteMapping("/{id}")
	public void deletar(@PathVariable Long id) {
		categoriaService.deletar(id);
	}

}
