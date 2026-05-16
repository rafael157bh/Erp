package com.dev.erp.repository;

import com.dev.erp.model.Pessoa;
import com.dev.erp.model.Produto;
import com.dev.erp.model.Venda;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

// Todos estendem JpaRepository — Spring gera o SQL automaticamente
public interface VendaRepository extends JpaRepository<Venda, Long> {
    List<Venda> findTop5ByOrderByDataDesc();
    long countByData(LocalDate data);

    @Query("SELECT SUM(i.preco * i.qtd) FROM ItemVenda i WHERE i.venda.data = :data")
    BigDecimal somaTotalHoje(@Param("data") LocalDate data);
}

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
    long countByAtivoTrue();
    List<Produto> findByAtivoTrue();
}

public interface PessoaRepository extends JpaRepository<Pessoa, Long> {
    long countByTipo(String tipo);
    List<Pessoa> findByTipo(String tipo);
}

public interface CaixaRepository extends JpaRepository<Caixa, Long> {}
