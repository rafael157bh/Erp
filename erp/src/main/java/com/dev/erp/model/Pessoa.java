package com.dev.erp.model;

import jakarta.persistence.Entity;

@Entity
@Table(name = "pessoas")
public class Pessoa {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String cpfCnpj;
    private String tipo;  // CLIENTE | FORNECEDOR
    private String telefone;
    private String email;
    // getters e setters...
}
