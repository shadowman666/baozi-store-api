package baozistore.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.io.Serializable;
import java.math.BigDecimal;

/* TRABALHO - DESENVOLVIMENTO WEB BACK-END
Aluno: Carlos Henrique Lavratti
RU: 712999
Esta classe representa os produtos da nossa loja (Baozi Store).
O Spring vai usar essa classe para criar a tabela no banco de dados H2.*/

@Entity // Avisa ao Spring que esta classe vai virar uma tabela no banco de dados
@Table(name = "tb_produtos") // Define o nome da tabela no banco
public class Produto implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id // Marca o campo abaixo como a chave primária (código único de cada produto)
    @GeneratedValue(strategy = GenerationType.IDENTITY) // O banco gera o ID automaticamente (1, 2, 3...)
    private Long id;

    private String nome;
    private BigDecimal preco;
    private Boolean estoque;

    // Construtor vazio (sem parâmetros) - O Spring exige isso para funcionar
    public Produto() {
    }

    // Construtor completo para facilitar quando formos criar um produto
    public Produto(Long id, String nome, BigDecimal preco, Boolean estoque) {
        this.id = id;
        this.nome = nome;
        this.preco = preco;
        this.estoque = estoque;
    }

    // --- GETTERS E SETTERS ---
    // Métodos padrão para ler (get) e alterar (set) as informações do produto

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

    public BigDecimal getPreco() {
        return preco;
    }

    public void setPreco(BigDecimal preco) {
        this.preco = preco;
    }

    public Boolean getEstoque() {
        return estoque;
    }

    public void setEstoque(Boolean estoque) {
        this.estoque = estoque;
    }
}