package com.dev.erp.controller;


import com.dev.erp.model.Venda;
import com.dev.erp.service.PessoaService;
import com.dev.erp.service.ProdutoService;
import com.dev.erp.service.VendaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/vendas")
public class VendaController {
    @Autowired private VendaService vendaService;
    @Autowired private PessoaService pessoaService;
    @Autowired private ProdutoService produtoService;

    @GetMapping
    public String lista(Model model) {
        model.addAttribute("vendas", vendaService.listarTodas());
        model.addAttribute("activePage", "vendas");
        return "vendas/lista";
    }

    @GetMapping("/nova")
    public String nova(Model model) {
        model.addAttribute("venda", new Venda());
        model.addAttribute("clientes", pessoaService.listarClientes());
        model.addAttribute("produtos", produtoService.listarAtivos());
        return "vendas/nova";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Venda venda, RedirectAttributes ra) {
        vendaService.salvar(venda);
        ra.addFlashAttribute("sucesso", "Venda registrada!");
        return "redirect:/vendas";
    }

}
