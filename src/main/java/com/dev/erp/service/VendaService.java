package com.dev.erp.service;


import com.dev.erp.model.Venda;
import com.dev.erp.repository.VendaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
    public class VendaService {

        @Autowired
        private VendaRepository vendaRepository;

        public List<Venda> listarTodas() { return vendaRepository.findAll(); }

        public Venda salvar(Venda venda) {
            venda.setData(LocalDate.now());
            venda.setStatus("Pendente");
            return vendaRepository.save(venda);
        }

        public Optional<Venda> buscarPorId(Long id) { return vendaRepository.findById(id); }

        public void cancelar(Long id) {
            vendaRepository.findById(id).ifPresent(v -> {
                v.setStatus("Cancelado");
                vendaRepository.save(v);
            });
        }
}
