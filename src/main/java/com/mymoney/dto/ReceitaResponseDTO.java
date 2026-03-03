package com.mymoney.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

public class ReceitaResponseDTO {

	private Long id;
	private BigDecimal valor;
	private LocalDate data;
	private String nome;
	private Long categoriaId;
	private String categoriaNome; // extra para facilitar visualização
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

	public String getCategoriaNome() {
		return categoriaNome;
	}

	public void setCategoriaNome(String categoriaNome) {
		this.categoriaNome = categoriaNome;
	}

	public Long getUsuarioId() {
		return usuarioId;
	}

	public void setUsuarioId(Long usuarioId) {
		this.usuarioId = usuarioId;
	}
    
	// equals, hashCode e toString iguais ao padrão do DespesaResponseDTO
	@Override
	public int hashCode() {
		return Objects.hash(categoriaId, categoriaNome, data, id, nome, usuarioId, valor);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		ReceitaResponseDTO other = (ReceitaResponseDTO) obj;
		return Objects.equals(categoriaId, other.categoriaId) && Objects.equals(categoriaNome, other.categoriaNome)
				&& Objects.equals(data, other.data) && Objects.equals(id, other.id) && Objects.equals(nome, other.nome)
				&& Objects.equals(usuarioId, other.usuarioId) && Objects.equals(valor, other.valor);
	}

	@Override
	public String toString() {
		return "ReceitaResponseDTO [id=" + id + ", valor=" + valor + ", data=" + data + ", nome=" + nome
				+ ", categoriaId=" + categoriaId + ", categoriaNome=" + categoriaNome + ", usuarioId=" + usuarioId
				+ "]";
	}

    

	
}