package com.senai.filmesapi.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.senai.filmesapi.entities.Filme;
import com.senai.filmesapi.repositories.FilmeRepository;

@Service
public class FilmeService {

	@Autowired
	private FilmeRepository repository;

	public List<Filme> listarTodos() {
		return repository.findAll();
	}

	public Filme salvar(Filme filme) {
		if (filme.getAnoLancamento() > 2025) {
			throw new IllegalArgumentException("O ano desse filme está inválido.");
		}
		return repository.save(filme);
	}

	public Filme buscarPorId(Long id) {
		Filme filme = repository.findById(id).orElse(null);
		return filme;
	}

	public Filme atualizarFilme(Long id, Filme novoFilme) {
		Filme existente = repository.findById(id).get();
		existente.setTitulo(novoFilme.getTitulo());
		existente.setDiretor(novoFilme.getDiretor());
		existente.setGenero(novoFilme.getGenero());
		existente.setAnoLancamento(novoFilme.getAnoLancamento());
		existente.setAvaliacao(novoFilme.getAvaliacao());
		existente.setClassificacaoIndicativa(novoFilme.getClassificacaoIndicativa());
		existente.setSinopse(novoFilme.getSinopse());
		return repository.save(existente);
	}

	public void deletarFilme(Long id) {
		Filme filme = buscarPorId(id);
		repository.delete(filme);
	}

}
