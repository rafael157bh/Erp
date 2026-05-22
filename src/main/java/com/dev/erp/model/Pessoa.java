package com.dev.erp.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "pessoas")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Pessoa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    private String cpfCnpj;
    private String email;
    private String telefone;

    @Column(nullable = false)
    private String tipo; // CLIENTE | FORNECEDOR

    private boolean ativo = true;
}
