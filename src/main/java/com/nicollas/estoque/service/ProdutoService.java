package com.nicollas.estoque.service;

import com.nicollas.estoque.model.Produto;
import com.nicollas.estoque.repository.ProdutoRepository;
import org.springframework.stereotype.Service;
import com.nicollas.estoque.exception.ProdutoNaoEncontradoException;

import java.util.List;

@Service
public class ProdutoService {

    private final ProdutoRepository repository;

    // Injeção de dependência via construtor
    public ProdutoService(ProdutoRepository repository) {
        this.repository = repository;
    }

    public List<Produto> listarTodos() {
        return repository.findAll();
    }

    public Produto buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ProdutoNaoEncontradoException("Produto não encontrado com id: " + id));
    }

    public Produto cadastrar(Produto produto) {
        if (repository.existsByNomeIgnoreCase(produto.getNome())) {
            throw new IllegalArgumentException("Já existe um produto com o nome: " + produto.getNome());
        }
        return repository.save(produto);
    }

    public Produto atualizar(Long id, Produto dadosAtualizados) {
        Produto existente = buscarPorId(id);
        existente.setNome(dadosAtualizados.getNome());
        existente.setPreco(dadosAtualizados.getPreco());
        existente.setQuantidade(dadosAtualizados.getQuantidade());
        existente.setCategoria(dadosAtualizados.getCategoria());
        return repository.save(existente);
    }

    public void deletar(Long id) {
        Produto existente = buscarPorId(id);
        repository.delete(existente);
    }
}