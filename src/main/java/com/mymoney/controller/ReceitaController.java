package com.mymoney.controller;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.mymoney.dto.ReceitaDTO;
import com.mymoney.dto.ReceitaResponseDTO;
import com.mymoney.model.Categoria;
import com.mymoney.model.Receita;
import com.mymoney.model.Usuario;
import com.mymoney.service.CategoriaService;
import com.mymoney.service.ReceitaService;
import com.mymoney.service.UsuarioService;

import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/receitas")
public class ReceitaController {

	private final ReceitaService receitaService;
	private final UsuarioService usuarioService;
	private final CategoriaService categoriaService;

	public ReceitaController(ReceitaService receitaService, UsuarioService usuarioService,
			CategoriaService categoriaService) {
		this.receitaService = receitaService;
		this.usuarioService = usuarioService;
		this.categoriaService = categoriaService;
	}

// ────────────────────────────────────────────────
// CRUD
// ────────────────────────────────────────────────

	@PostMapping
	public ResponseEntity<ReceitaResponseDTO> criar(@Valid @RequestBody ReceitaDTO dto) {
		Usuario usuario = usuarioService.buscarPorId(dto.getUsuarioId());
		Categoria categoria = categoriaService.buscarPorId(dto.getCategoriaId());

		Receita receita = new Receita();
		receita.setValor(dto.getValor());
		receita.setData(dto.getData());
		receita.setNome(dto.getNome());
		receita.setCategoria(categoria);
		receita.setUsuario(usuario);

		Receita salva = receitaService.criarReceita(receita, usuario);

		return ResponseEntity.status(HttpStatus.CREATED).body(toResponseDTO(salva));
	}

	@GetMapping("/{id}")
	public ResponseEntity<ReceitaResponseDTO> buscarPorId(@PathVariable Long id, @RequestParam Long usuarioId) {
		Receita receita = receitaService.buscarPorId(id, getUsuario(usuarioId))
				.orElseThrow(() -> new RuntimeException("Receita não encontrada ou não pertence ao usuário"));

		return ResponseEntity.ok(toResponseDTO(receita));
	}

	@PutMapping("/{id}")
	public ResponseEntity<ReceitaResponseDTO> atualizar(@PathVariable Long id, @Valid @RequestBody ReceitaDTO dto) {
		Usuario usuario = getUsuario(dto.getUsuarioId());

		Receita receitaAtualizada = new Receita();
		receitaAtualizada.setValor(dto.getValor());
		receitaAtualizada.setData(dto.getData());
		receitaAtualizada.setNome(dto.getNome());
		receitaAtualizada.setCategoria(categoriaService.buscarPorId(dto.getCategoriaId()));

		Receita atualizada = receitaService.atualizarReceita(id, receitaAtualizada, usuario);

		return ResponseEntity.ok(toResponseDTO(atualizada));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deletar(@PathVariable Long id, @RequestParam Long usuarioId) {
		receitaService.deletarReceita(id, getUsuario(usuarioId));
		return ResponseEntity.noContent().build();
	}

	// ────────────────────────────────────────────────
	// Consultas / Relatórios
	// ────────────────────────────────────────────────

	@GetMapping
	public ResponseEntity<List<ReceitaResponseDTO>> listarTodas(@RequestParam Long usuarioId) {
		Usuario usuario = getUsuario(usuarioId);
		List<Receita> receitas = receitaService.listarTodasDoUsuario(usuario);
		return ResponseEntity.ok(receitas.stream().map(this::toResponseDTO).collect(Collectors.toList()));
	}

	@GetMapping("/periodo")
	public ResponseEntity<List<ReceitaResponseDTO>> listarPorPeriodo(@RequestParam Long usuarioId,
			@RequestParam String inicio, @RequestParam String fim) {
		Usuario usuario = getUsuario(usuarioId);
		LocalDate dataInicio = LocalDate.parse(inicio);
		LocalDate dataFim = LocalDate.parse(fim);

		List<Receita> receitas = receitaService.listarDoPeriodo(usuario, dataInicio, dataFim);
		return ResponseEntity.ok(receitas.stream().map(this::toResponseDTO).collect(Collectors.toList()));
	}

	@GetMapping("/total-periodo")
	public ResponseEntity<BigDecimal> totalPorPeriodo(@RequestParam Long usuarioId, @RequestParam String inicio,
			@RequestParam String fim) {
		Usuario usuario = getUsuario(usuarioId);
		LocalDate dataInicio = LocalDate.parse(inicio);
		LocalDate dataFim = LocalDate.parse(fim);

		BigDecimal total = receitaService.calcularTotalReceitasPeriodo(usuario, dataInicio, dataFim);
		return ResponseEntity.ok(total);
	}

	// ────────────────────────────────────────────────
	// Helpers
	// ────────────────────────────────────────────────

	private ReceitaResponseDTO toResponseDTO(Receita receita) {
		ReceitaResponseDTO dto = new ReceitaResponseDTO();
		dto.setId(receita.getId());
		dto.setValor(receita.getValor());
		dto.setData(receita.getData());
		dto.setNome(receita.getNome());
		dto.setCategoriaId(receita.getCategoria().getId());
		dto.setCategoriaNome(receita.getCategoria().getNome());
		dto.setUsuarioId(receita.getUsuario().getId());
		return dto;
	}

	private Usuario getUsuario(Long usuarioId) {
		return usuarioService.buscarPorId(usuarioId);
	}

	@ExceptionHandler(EntityNotFoundException.class)
	@ResponseStatus(HttpStatus.NOT_FOUND)
	public ResponseEntity<String> handleNotFound(EntityNotFoundException ex) {
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
	}
}
