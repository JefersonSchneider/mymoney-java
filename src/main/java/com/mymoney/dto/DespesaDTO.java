package com.mymoney.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class DespesaDTO {

	private Long id;

	@NotNull(message = "Valor é obrigatório")
	@Positive(message = "Valor deve ser maior que zero")
	private BigDecimal valor;

	@NotNull(message = "Data é obrigatória")
	private LocalDate data;

	private String nome; // era descricao antes

	@NotNull(message = "Categoria é obrigatória")
	private Long categoriaId;

	@NotNull(message = "Usuário é obrigatório (para testes sem auth)")
	private Long usuarioId; // TEMPORÁRIO - remover quando tiver autenticação

	// Getters e Setters
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public BigDecimal getValor() {
		return valor;
	}

	public void setValor(BigDecimal valor) {
		this.valor = valor;
	}

	public LocalDate getData() {
		return data;
	}

	public void setData(LocalDate data) {
		this.data = data;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public Long getCategoriaId() {
		return categoriaId;
	}

	public void setCategoriaId(Long categoriaId) {
		this.categoriaId = categoriaId;
	}

	public Long getUsuarioId() {
		return usuarioId;
	}

	public void setUsuarioId(Long usuarioId) {
		this.usuarioId = usuarioId;
	}

	// equals e hashCode (baseados em id)
	@Override
	public boolean equals(Object o) {
		if (this == o)
			return true;
		if (!(o instanceof DespesaDTO))
			return false;
		DespesaDTO that = (DespesaDTO) o;
		return Objects.equals(id, that.id);
	}

	@Override
	public int hashCode() {
		return Objects.hash(id);
	}

	// toString
	@Override
	public String toString() {
		return "DespesaDTO{" + "id=" + id + ", valor=" + valor + ", data=" + data + ", nome='" + nome + '\''
				+ ", categoriaId=" + categoriaId + ", usuarioId=" + usuarioId + '}';
	}
}