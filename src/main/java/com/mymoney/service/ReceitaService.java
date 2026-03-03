package com.mymoney.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.mymoney.model.Receita;
import com.mymoney.model.TipoCategoria;
import com.mymoney.model.Usuario;
import com.mymoney.repository.ReceitaRepository;

import org.springframework.transaction.annotation.Transactional;

@Service
public class ReceitaService {

	private final ReceitaRepository receitaRepository;

	// Injeção via construtor
	public ReceitaService(ReceitaRepository receitaRepository) {
		this.receitaRepository = receitaRepository;
	}

	// ────────────────────────────────────────────────
	// CRUD básico
	// ────────────────────────────────────────────────

	@Transactional
	public Receita criarReceita(Receita receita, Usuario usuarioLogado) {
		// Validações básicas
		if (receita.getValor() == null || receita.getValor().compareTo(BigDecimal.ZERO) <= 0) {
			throw new IllegalArgumentException("O valor da receita deve ser maior que zero");
		}
		if (receita.getData() == null) {
			throw new IllegalArgumentException("A data da receita é obrigatória");
		}
		if (receita.getCategoria() == null) {
			throw new IllegalArgumentException("A categoria é obrigatória");
		}

		if (!receita.getCategoria().isAtivo()) {
			throw new IllegalArgumentException("Não é possível criar receita em uma categoria inativa");
		}

		TipoCategoria tipoCategoria = receita.getCategoria().getTipo();
		if (tipoCategoria != TipoCategoria.CREDITO) {
			throw new IllegalArgumentException("Não é possível criar receita nesta categoria. " + "Tipo da categoria: "
					+ tipoCategoria + " (esperado: CREDITO ou AMBOS)");
		}

		// Garante que a receita pertence ao usuário logado
		receita.setUsuario(usuarioLogado);

		return receitaRepository.save(receita);
	}

    @Transactional(readOnly = true)
	public Optional<Receita> buscarPorId(Long id, Usuario usuarioLogado) {
		return receitaRepository.findById(id).filter(r -> r.getUsuario().getId().equals(usuarioLogado.getId()));
	}

    @Transactional 
	public Receita atualizarReceita(Long id, Receita receitaAtualizada, Usuario usuarioLogado) {
		Receita receitaExistente = buscarPorId(id, usuarioLogado)
				.orElseThrow(() -> new IllegalArgumentException("Receita não encontrada ou não pertence ao usuário"));

		// Atualiza apenas os campos permitidos
		receitaExistente.setNome(receitaAtualizada.getNome());
		receitaExistente.setValor(receitaAtualizada.getValor());
		receitaExistente.setData(receitaAtualizada.getData());
		receitaExistente.setCategoria(receitaAtualizada.getCategoria());

		if (receitaExistente.getValor().compareTo(BigDecimal.ZERO) <= 0) {
			throw new IllegalArgumentException("O valor da receita deve ser maior que zero");
		}

		return receitaRepository.save(receitaExistente);
	}

	@Transactional
	public void deletarReceita(Long id, Usuario usuarioLogado) {
		Receita receita = buscarPorId(id, usuarioLogado)
				.orElseThrow(() -> new IllegalArgumentException("Receita não encontrada ou não pertence ao usuário"));

		receitaRepository.delete(receita);
	}

	// ────────────────────────────────────────────────
	// Consultas úteis para relatórios e listagens
	// ────────────────────────────────────────────────

	@Transactional(readOnly = true)
	public List<Receita> listarTodasDoUsuario(Usuario usuarioLogado) {
		return receitaRepository.findByUsuarioId(usuarioLogado.getId());
	}

	@Transactional(readOnly = true)
	public List<Receita> listarDoPeriodo(Usuario usuarioLogado, LocalDate inicio, LocalDate fim) {
		if (inicio.isAfter(fim)) {
			throw new IllegalArgumentException("Data inicial não pode ser após a data final");
		}
		return receitaRepository.findByUsuarioIdAndDataBetween(usuarioLogado.getId(), inicio, fim);
	}

	@Transactional(readOnly = true)
	public BigDecimal calcularTotalReceitasPeriodo(Usuario usuarioLogado, LocalDate inicio, LocalDate fim) {
		if (inicio.isAfter(fim)) {
			throw new IllegalArgumentException("Data inicial não pode ser após a data final");
		}
		return receitaRepository.calcularTotalReceitas(usuarioLogado.getId(), inicio, fim);
	}

	@Transactional(readOnly = true)
	public List<Receita> listarPorCategoria(Usuario usuarioLogado, Long categoriaId) {
		return receitaRepository.findByUsuarioIdAndCategoriaId(usuarioLogado.getId(), categoriaId);
	}
}
