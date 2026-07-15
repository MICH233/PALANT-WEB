package com.spring.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.spring.model.entidad.Pedido;
import com.spring.service.PedidoService;

@Controller
@RequestMapping("/pedido")
public class PedidoController {

    @Autowired
    private PedidoService service;

    @GetMapping
    public String listar(Model model){

        model.addAttribute("pedido", new Pedido());
        model.addAttribute("listaPedidos", service.listar());

        return "pedido";
    }

    @PostMapping("/guardar")
    public String guardar(Pedido pedido){

        if(pedido.getIdPedido()==0){
            service.guardar(pedido);
        }else{
            service.actualizar(pedido);
        }

        return "redirect:/pedido";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable int id, Model model){

        model.addAttribute("pedido", service.buscar(id));
        model.addAttribute("listaPedidos", service.listar());

        return "pedido";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable int id){

        service.eliminar(id);

        return "redirect:/pedido";
    }

    @GetMapping("/buscar")
    public String buscar(@RequestParam int id, Model model){

        model.addAttribute("pedido", service.buscar(id));
        model.addAttribute("listaPedidos", service.listar());

        return "pedido";
    }

}