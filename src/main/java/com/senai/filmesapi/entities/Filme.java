package com.senai.filmesapi.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "tb_filmes")
public class Filme {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(nullable = false, length = 120)
	private String titulo;
	@Column(length = 100)
	private String diretor;
	@Column(length = 50)
	private String genero;
	@Column(nullable = false)
	private int anoLancamento;
	@Column(precision = 2)
	private double avaliacao;
	@Column(length = 20)
	private String classificacaoIndicativa;
	@Column(length = 500)
	private String sinopse;
	
	public Filme() {
		
	}
	
	public Filme(String titulo, String diretor, String genero, int anoLancamento, double avaliacao, String classificacaoIndicativa, String sinopse) {
		this.titulo = titulo;
		this.diretor = diretor;
		this.genero = genero;
		this.anoLancamento = anoLancamento;
		this.avaliacao = avaliacao;
		this.classificacaoIndicativa = classificacaoIndicativa;
		this.sinopse = sinopse;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getDiretor() {
		return diretor;
	}

	public void setDiretor(String diretor) {
		this.diretor = diretor;
	}

	public String getGenero() {
		return genero;
	}

	public void setGenero(String genero) {
		this.genero = genero;
	}

	public int getAnoLancamento() {
		return anoLancamento;
	}

	public void setAnoLancamento(int anoLancamento) {
		this.anoLancamento = anoLancamento;
	}

	public double getAvaliacao() {
		return avaliacao;
	}

	public void setAvaliacao(double avaliacao) {
		this.avaliacao = avaliacao;
	}

	public String getClassificacaoIndicativa() {
		return classificacaoIndicativa;
	}

	public void setClassificacaoIndicativa(String classificacaoIndicativa) {
		this.classificacaoIndicativa = classificacaoIndicativa;
	}

	public String getSinopse() {
		return sinopse;
	}

	public void setSinopse(String sinopse) {
		this.sinopse = sinopse;
	}
	
	

}
