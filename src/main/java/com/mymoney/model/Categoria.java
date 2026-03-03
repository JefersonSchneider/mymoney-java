package com.mymoney.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="categorias")
public class Categoria {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable = false, length = 100)
	private String nome;

	@Enumerated(EnumType.STRING)
	private TipoCategoria tipo; // Debito ou Credito

	private String descricao;
	
	@Column(nullable = false)
	private boolean ativo = true;

	@ManyToOne
    @JoinColumn(name = "usuario_id")
	private Usuario usuario;

	public Categoria() {
	} // Construtor vazio (obrigatório para JPA)

	public Categoria(String nome, TipoCategoria tipo, String descricao, Usuario usuario) {
		this.nome = nome;
		this.tipo = tipo;
		this.descricao = descricao;
		this.usuario = usuario;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public TipoCategoria getTipo() {
		return tipo;
	}

	public void setTipo(TipoCategoria tipo) {
		this.tipo = tipo;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public boolean isAtivo() {
		return ativo;
	}

	public void setAtivo(boolean ativo) {
		this.ativo = ativo;
	}

	public Usuario getUsuario() {
		return usuario;
	}

	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
	}
	
	 // Relacionamentos futuros:
    // @OneToMany(mappedBy = "categoria")
    // private List<Despesa> despesas;
    //
    // @OneToMany(mappedBy = "categoria")
    // private List<Receita> receitas;


}
