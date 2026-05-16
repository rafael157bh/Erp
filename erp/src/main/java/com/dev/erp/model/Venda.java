package com.dev.erp.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;

@Entity
@Table(name = "vendas")
public class Venda {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "pessoa_id")
    private Pessoa cliente;

    private LocalDate data;
    private String status;   // Aprovado | Pendente | Cancelado

    @OneToMany(mappedBy = "venda", cascade = CascadeType.ALL)
    private List<ItemVenda> itens = new ArrayList<>();

    // getters e setters...

    public String getValorFormatado() {
        BigDecimal total = itens.stream()
                .map(i -> i.getPreco().multiply(BigDecimal.valueOf(i.getQtd())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        return "R$ " + String.format("%,.2f", total);
    }

    public int getQtdItens() { return itens.size(); }
}
