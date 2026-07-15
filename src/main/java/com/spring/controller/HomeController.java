package com.spring.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.spring.service.ClienteService;
import com.spring.service.PagoService;
import com.spring.service.PedidoService;
import com.spring.service.ProductoService;

@Controller
public class HomeController {

    @Autowired
    private ProductoService productoService;

    @Autowired
    private ClienteService clienteService;

    @Autowired
    private PedidoService pedidoService;

    @Autowired
    private PagoService pagoService;

    @GetMapping("/")
    public String inicio(Model model){

        model.addAttribute("lista", productoService.listar());

        model.addAttribute("totalProductos", productoService.contar());

        model.addAttribute("totalClientes", clienteService.contar());

        model.addAttribute("totalPedidos", pedidoService.contar());

        model.addAttribute("totalVentas", pagoService.totalVentas());

        return "index";
    }
}