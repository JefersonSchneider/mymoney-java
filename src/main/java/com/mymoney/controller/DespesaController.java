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

import com.mymoney.dto.DespesaDTO;
import com.mymoney.dto.DespesaResponseDTO;
import com.mymoney.model.Categoria;
import com.mymoney.model.Despesa;
import com.mymoney.model.Usuario;
import com.mymoney.service.CategoriaService;
import com.mymoney.service.DespesaService;
import com.mymoney.service.UsuarioService;

import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/despesas")
public class DespesaController {

	private final DespesaService despesaService;
	private final UsuarioService usuarioService; // injete se tiver
	private final CategoriaService categoriaService; // injete se tiver

	public DespesaController(DespesaService despesaService, UsuarioService usuarioService,
			CategoriaService categoriaService) {
		this.despesaService = despesaService;
		this.usuarioService = usuarioService;
		this.categoriaService = categoriaService;
	}

	// ────────────────────────────────────────────────
	// CRUD
	// ────────────────────────────────────────────────

	@PostMapping
	public ResponseEntity<DespesaResponseDTO> criar(@Valid @RequestBody DespesaDTO dto) {
		// Busca entidades relacionadas (temporário sem auth)
		Usuario usuario = usuarioService.buscarPorId(dto.getUsuarioId());
		

		Categoria categoria = categoriaService.buscarPorId(dto.getCategoriaId());

		// Cria a entidade
		Despesa despesa = new Despesa();
		despesa.setValor(dto.getValor());
		despesa.setData(dto.getData());
		despesa.setNome(dto.getNome());
		despesa.setCategoria(categoria);
		despesa.setUsuario(usuario);

		Despesa salva = despesaService.criarDespesa(despesa, usuario);

		return ResponseEntity.status(HttpStatus.CREATED).body(toResponseDTO(salva));
	}

	@GetMapping("/{id}")
	public ResponseEntity<DespesaResponseDTO> buscarPorId(@PathVariable Long id, @RequestParam Long usuarioId) { // temporário
		Despesa despesa = despesaService.buscarPorId(id, getUsuario(usuarioId))
				.orElseThrow(() -> new RuntimeException("Despesa não encontrada ou não pertence ao usuário"));

		return ResponseEntity.ok(toResponseDTO(despesa));
	}

	@PutMapping("/{id}")
	public ResponseEntity<DespesaResponseDTO> atualizar(@PathVariable Long id, @Valid @RequestBody DespesaDTO dto) {
		Usuario usuario = getUsuario(dto.getUsuarioId());

		Despesa despesaAtualizada = new Despesa();
		despesaAtualizada.setValor(dto.getValor());
		despesaAtualizada.setData(dto.getData());
		despesaAtualizada.setNome(dto.getNome());
		despesaAtualizada.setCategoria(categoriaService.buscarPorId(dto.getCategoriaId()));

		Despesa atualizada = despesaService.atualizarDespesa(id, despesaAtualizada, usuario);

		return ResponseEntity.ok(toResponseDTO(atualizada));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deletar(@PathVariable Long id, @RequestParam Long usuarioId) {
		despesaService.deletarDespesa(id, getUsuario(usuarioId));
		return ResponseEntity.noContent().build();
	}

	// ────────────────────────────────────────────────
	// Consultas / Relatórios
	// ────────────────────────────────────────────────

	@GetMapping
	public ResponseEntity<List<DespesaResponseDTO>> listarTodas(@RequestParam Long usuarioId) {
		Usuario usuario = getUsuario(usuarioId);
		List<Despesa> despesas = despesaService.listarTodasDoUsuario(usuario);
		return ResponseEntity.ok(despesas.stream().map(this::toResponseDTO).collect(Collectors.toList()));
	}

	@GetMapping("/periodo")
	public ResponseEntity<List<DespesaResponseDTO>> listarPorPeriodo(@RequestParam Long usuarioId,
			@RequestParam String inicio, // formato: yyyy-MM-dd
			@RequestParam String fim) {

		Usuario usuario = getUsuario(usuarioId);
		LocalDate dataInicio = LocalDate.parse(inicio);
		LocalDate dataFim = LocalDate.parse(fim);

		List<Despesa> despesas = despesaService.listarDoPeriodo(usuario, dataInicio, dataFim);
		return ResponseEntity.ok(despesas.stream().map(this::toResponseDTO).collect(Collectors.toList()));
	}

	@GetMapping("/total-periodo")
	public ResponseEntity<BigDecimal> totalPorPeriodo(@RequestParam Long usuarioId, @RequestParam String inicio,
			@RequestParam String fim) {

		Usuario usuario = getUsuario(usuarioId);
		LocalDate dataInicio = LocalDate.parse(inicio);
		LocalDate dataFim = LocalDate.parse(fim);

		BigDecimal total = despesaService.calcularTotalDespesasPeriodo(usuario, dataInicio, dataFim);
		return ResponseEntity.ok(total);
	}

	// ────────────────────────────────────────────────
	// Helpers
	// ────────────────────────────────────────────────

	private DespesaResponseDTO toResponseDTO(Despesa despesa) {
		DespesaResponseDTO dto = new DespesaResponseDTO();
		dto.setId(despesa.getId());
		dto.setValor(despesa.getValor());
		dto.setData(despesa.getData());
		dto.setNome(despesa.getNome());
		dto.setCategoriaId(despesa.getCategoria().getId());
		dto.setCategoriaNome(despesa.getCategoria().getNome());
		dto.setUsuarioId(despesa.getUsuario().getId());
		return dto;
	}

	private Usuario getUsuario(Long usuarioId) {
		// TEMPORÁRIO - quando tiver auth, virá do SecurityContext
		return usuarioService.buscarPorId(usuarioId);
	}
	
	@ExceptionHandler(EntityNotFoundException.class)
	@ResponseStatus(HttpStatus.NOT_FOUND)
	public ResponseEntity<String> handleNotFound(EntityNotFoundException ex) {
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
	}
}