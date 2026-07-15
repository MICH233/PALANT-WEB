package com.spring.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.spring.model.entidad.Cliente;
import com.spring.service.ClienteService;

@Controller
@RequestMapping("/cliente")
public class ClienteController {

    @Autowired
    private ClienteService service;

    @GetMapping
    public String listar(Model model) {

        model.addAttribute("cliente", new Cliente());
        model.addAttribute("listaClientes", service.listar());

        return "cliente";

    }

    @PostMapping("/guardar")
    public String guardar(Cliente cliente) {

        if(cliente.getIdCliente()==0) {
            service.guardar(cliente);
        }else {
            service.actualizar(cliente);
        }

        return "redirect:/cliente";

    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable int id, Model model) {

        model.addAttribute("cliente", service.buscar(id));
        model.addAttribute("listaClientes", service.listar());

        return "cliente";

    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable int id) {

        service.eliminar(id);

        return "redirect:/cliente";

    }

    @GetMapping("/buscar")
    public String buscar(@RequestParam int id, Model model) {

        model.addAttribute("cliente", service.buscar(id));
        model.addAttribute("listaClientes", service.listar());

        return "cliente";

    }

}