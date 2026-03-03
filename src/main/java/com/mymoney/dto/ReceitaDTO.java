package com.mymoney.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class ReceitaDTO {

	private Long id;

	@NotNull(message = "Valor é obrigatório")
	@Positive(message = "Valor deve ser maior que zero")
	private BigDecimal valor;

	@NotNull(message = "Data é obrigatória")
	private LocalDate data;

	private String nome;

	@NotNull(message = "Categoria é obrigatória")
	private Long categoriaId;

	@NotNull(message = "Usuário é obrigatório (para testes sem auth)")
	private Long usuarioId;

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

	// equals, hashCode e toString iguais ao padrão do DespesaDTO

	@Override
	public int hashCode() {
		return Objects.hash(categoriaId, data, id, nome, usuarioId, valor);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		ReceitaDTO other = (ReceitaDTO) obj;
		return Objects.equals(categoriaId, other.categoriaId) && Objects.equals(data, other.data)
				&& Objects.equals(id, other.id) && Objects.equals(nome, other.nome)
				&& Objects.equals(usuarioId, other.usuarioId) && Objects.equals(valor, other.valor);
	}

	@Override
	public String toString() {
		return "ReceitaDTO [id=" + id + ", valor=" + valor + ", data=" + data + ", nome=" + nome + ", categoriaId="
				+ categoriaId + ", usuarioId=" + usuarioId + "]";
	}
	
	

}