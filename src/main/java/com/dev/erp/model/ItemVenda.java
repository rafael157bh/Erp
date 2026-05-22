package com.dev.erp.model;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;

@Entity // <--- ADICIONE ISTO AQUI
@Table(name = "itens_venda") // Opcional: define o nome da tabela no banco
@Data
public class ItemVenda {

    @Id // <--- ESSENCIAL: Define que este é o identificador
    @GeneratedValue(strategy = GenerationType.IDENTITY) // <--- Faz o banco gerar o ID automaticamente
    private Long id;

    private BigDecimal preco;
    private int qtd;

    // Construtores
    public ItemVenda() {}

    public ItemVenda(BigDecimal preco, int qtd) {
        this.preco = preco;
        this.qtd = qtd;
    }

    @ManyToOne
    @JoinColumn(name = "venda_id")
    private Venda venda;

    // Getters e Setters
    public BigDecimal getPreco() {
        return preco;
    }

    public void setPreco(BigDecimal preco) {
        this.preco = preco;
    }

    public int getQtd() {
        return qtd;
    }

    public void setQtd(int qtd) {
        this.qtd = qtd;
    }
}