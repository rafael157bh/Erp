package com.dev.erp.controller;


import ch.qos.logback.core.model.Model;
import com.dev.erp.service.DashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @Autowired private DashboardService dashboardService;

    @GetMapping("/home")
    public String home(Model model){
        model.addAttribute("pageTitle", "Dashboard");
        model.addAttribute("activePage", "home");
        model.addAttribute("faturamentoHoje", dashboardService.getFaturamentoHoje());
        model.addAttribute("vendasHoje", dashboardService.getVendasHoje());
        model.addAttribute("totalProdutos", dashboardService.getTotalProdutos());
        model.addAttribute("totalClientes", dashboardService.getTotalClientes());
        model.addAttribute("ultimasVendas", dashboardService.getUltimasVendas());
        model.addAttribute("userName",  "Administrador");
        model.addAttribute("userRole",  "Admin");
        return "home";
    }
}
