package baozistore.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import baozistore.model.Produto;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {
    // Ao herdar de JpaRepository, o Spring gera automaticamente
    // todos os comandos SQL (salvar, listar, buscar por id, deletar)
}