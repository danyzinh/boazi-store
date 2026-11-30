package br.com.baozistore.baozi_store.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;

import br.com.baozistore.baozi_store.repository.ProdutoRepository;
import br.com.baozistore.baozi_store.model.Produto;

import java.util.List;

@RestController
@RequestMapping("/produtos")

public class ProdutoController {
	private final ProdutoRepository produtoRepository;

	public ProdutoController(ProdutoRepository produtoRepository) {
	    this.produtoRepository = produtoRepository;
	}
	@PostMapping
	public Produto salvar(@RequestBody Produto produto) {
	    return produtoRepository.save(produto);
	}
	@GetMapping
	public List<Produto> listar() {
	    return produtoRepository.findAll();
	}
	@GetMapping("/{id}")
	public Produto buscarPorId(@PathVariable Long id) {
	    return produtoRepository.findById(id).orElse(null);
	}
	@PutMapping("/{id}")
	public Produto atualizar(@PathVariable Long id, @RequestBody Produto produto) {
	    produto.setId(id);
	    return produtoRepository.save(produto);
	}
	@DeleteMapping("/{id}")
	public void excluir(@PathVariable Long id) {
	    produtoRepository.deleteById(id);
	}
	

}