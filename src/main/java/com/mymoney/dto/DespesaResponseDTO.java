package com.mymoney.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

public class DespesaResponseDTO {

	private Long id;
	private BigDecimal valor;
	private LocalDate data;
	private String nome;
	private Long categoriaId;
	private String categoriaNome; // extra para facilitar visualização no frontend/Postman
	private Long usuarioId;

	// Getters
	public Long getId() {
		return id;
	}

	public BigDecimal getValor() {
		return valor;
	}

	public LocalDate getData() {
		return data;
	}

	public String getNome() {
		return nome;
	}

	public Long getCategoriaId() {
		return categoriaId;
	}

	public String getCategoriaNome() {
		return categoriaNome;
	}

	public Long getUsuarioId() {
		return usuarioId;
	}

	// Setters
	public void setId(Long id) {
		this.id = id;
	}

	public void setValor(BigDecimal valor) {
		this.valor = valor;
	}

	public void setData(LocalDate data) {
		this.data = data;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public void setCategoriaId(Long categoriaId) {
		this.categoriaId = categoriaId;
	}

	public void setCategoriaNome(String categoriaNome) {
		this.categoriaNome = categoriaNome;
	}

	public void setUsuarioId(Long usuarioId) {
		this.usuarioId = usuarioId;
	}

	// equals e hashCode (baseado em id, como no DTO de entrada)
	@Override
	public boolean equals(Object o) {
		if (this == o)
			return true;
		if (o == null || getClass() != o.getClass())
			return false;
		DespesaResponseDTO that = (DespesaResponseDTO) o;
		return Objects.equals(id, that.id);
	}

	@Override
	public int hashCode() {
		return Objects.hash(id);
	}

	// toString para debug
	@Override
	public String toString() {
		return "DespesaResponseDTO{" + "id=" + id + ", valor=" + valor + ", data=" + data + ", nome='" + nome + '\''
				+ ", categoriaId=" + categoriaId + ", categoriaNome='" + categoriaNome + '\'' + ", usuarioId="
				+ usuarioId + '}';
	}
}