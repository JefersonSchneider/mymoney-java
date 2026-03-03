package com.mymoney.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mymoney.model.Despesa;
import com.mymoney.model.TipoCategoria;
import com.mymoney.model.Usuario;
import com.mymoney.repository.DespesaRepository;

@Service
public class DespesaService {

	private final DespesaRepository despesaRepository;

	// Injeção via construtor (melhor prática)
	public DespesaService(DespesaRepository despesaRepository) {
		this.despesaRepository = despesaRepository;
	}

	// ────────────────────────────────────────────────
	// CRUD básico
	// ────────────────────────────────────────────────

	@Transactional
	public Despesa criarDespesa(Despesa despesa, Usuario usuarioLogado) {
		// Validações básicas
		if (despesa.getValor() == null || despesa.getValor().compareTo(BigDecimal.ZERO) <= 0) {
			throw new IllegalArgumentException("O valor da despesa deve ser maior que zero");
		}
		if (despesa.getData() == null) {
			throw new IllegalArgumentException("A data da despesa é obrigatória");
		}
		if (despesa.getCategoria() == null) {
			throw new IllegalArgumentException("A categoria é obrigatória");
		}

		if (!despesa.getCategoria().isAtivo()) {
			throw new IllegalArgumentException("Não é possível criar despesa em uma categoria inativa");
		}

		TipoCategoria tipoCategoria = despesa.getCategoria().getTipo();
		if (tipoCategoria != TipoCategoria.DEBITO)  {
			throw new IllegalArgumentException("Não é possível criar despesa nesta categoria. " + "Tipo da categoria: "
					+ tipoCategoria + " (esperado: DEBITO ou AMBOS)");
		}

		// Garante que a despesa pertence ao usuário logado
		despesa.setUsuario(usuarioLogado);

		return despesaRepository.save(despesa);
	}

	@Transactional(readOnly = true)
	public Optional<Despesa> buscarPorId(Long id, Usuario usuarioLogado) {
		return despesaRepository.findById(id).filter(d -> d.getUsuario().getId().equals(usuarioLogado.getId()));
	}

	@Transactional
	public Despesa atualizarDespesa(Long id, Despesa despesaAtualizada, Usuario usuarioLogado) {
		Despesa despesaExistente = buscarPorId(id, usuarioLogado)
				.orElseThrow(() -> new IllegalArgumentException("Despesa não encontrada ou não pertence ao usuário"));

		// Atualiza apenas os campos permitidos
		despesaExistente.setNome(despesaAtualizada.getNome());
		despesaExistente.setValor(despesaAtualizada.getValor());
		despesaExistente.setData(despesaAtualizada.getData());
		despesaExistente.setCategoria(despesaAtualizada.getCategoria());

		// valor não pode ficar negativo ou zero
		if (despesaExistente.getValor().compareTo(BigDecimal.ZERO) <= 0) {
			throw new IllegalArgumentException("O valor da despesa deve ser maior que zero");
		}

		return despesaRepository.save(despesaExistente);
	}

	@Transactional
	public void deletarDespesa(Long id, Usuario usuarioLogado) {
		Despesa despesa = buscarPorId(id, usuarioLogado)
				.orElseThrow(() -> new IllegalArgumentException("Despesa não encontrada ou não pertence ao usuário"));

		despesaRepository.delete(despesa);
	}

	// ────────────────────────────────────────────────
	// Consultas úteis para relatórios e listagens
	// ────────────────────────────────────────────────

	@Transactional(readOnly = true)
	public List<Despesa> listarTodasDoUsuario(Usuario usuarioLogado) {
		return despesaRepository.findByUsuarioId(usuarioLogado.getId());
	}

	@Transactional(readOnly = true)
	public List<Despesa> listarDoPeriodo(Usuario usuarioLogado, LocalDate inicio, LocalDate fim) {
		if (inicio.isAfter(fim)) {
			throw new IllegalArgumentException("Data inicial não pode ser após a data final");
		}
		return despesaRepository.findByUsuarioIdAndDataBetween(usuarioLogado.getId(), inicio, fim);
	}

	@Transactional(readOnly = true)
	public BigDecimal calcularTotalDespesasPeriodo(Usuario usuarioLogado, LocalDate inicio, LocalDate fim) {
		if (inicio.isAfter(fim)) {
			throw new IllegalArgumentException("Data inicial não pode ser após a data final");
		}
		return despesaRepository.calcularTotalDespesas(usuarioLogado.getId(), inicio, fim);
	}

	@Transactional(readOnly = true)
	public List<Despesa> listarPorCategoria(Usuario usuarioLogado, Long categoriaId) {
		return despesaRepository.findByUsuarioIdAndCategoriaId(usuarioLogado.getId(), categoriaId);
	}
}