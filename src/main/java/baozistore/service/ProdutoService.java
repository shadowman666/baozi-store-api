package baozistore.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import baozistore.model.Produto;
import baozistore.repository.ProdutoRepository;

@Service
public class ProdutoService {

    @Autowired
    private ProdutoRepository produtoRepository;

    // Listar todos os produtos
    public List<Produto> listarTodos() {
        return produtoRepository.findAll();
    }

    // Buscar produto pelo ID
    public Optional<Produto> buscarPorId(Long id) {
        return produtoRepository.findById(id);
    }

    // Salvar um novo produto ou atualizar
    public Produto salvar(Produto produto) {
        return produtoRepository.save(produto);
    }

    // Deletar um produto pelo ID
    public void deletarPorId(Long id) {
        produtoRepository.deleteById(id);
    }
}