package com.dev.erp.service;

import com.dev.erp.model.Venda;
import com.dev.erp.repository.PessoaRepository;
import com.dev.erp.repository.ProdutoRepository;
import com.dev.erp.repository.VendaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service

public class DashboardService {

    @Autowired private VendaRepository vendaRepository;
    @Autowired private ProdutoRepository produtoRepository;
    @Autowired private PessoaRepository pessoaRepository;

    public String getFaturamentoHoje() {
        BigDecimal total = vendaRepository.somaTotalHoje(LocalDate.now());
        return "R$ " + String.format("%,.2f", total != null ? total : BigDecimal.ZERO);
    }

    public long getVendasHoje() {
        return vendaRepository.countByData(LocalDate.now());
    }

    public long getTotalProdutos() {
        return produtoRepository.countByAtivoTrue();
    }

    public long getTotalClientes() {
        return pessoaRepository.countByTipo("CLIENTE");
    }

    public List<Venda> getUltimasVendas() {
        return vendaRepository.findTop5ByOrderByDataDesc();
    }
}
