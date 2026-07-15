package com.spring.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.spring.model.entidad.Pago;
import com.spring.service.PagoService;

@Controller
@RequestMapping("/pago")
public class PagoController {

    @Autowired
    private PagoService service;

    @GetMapping
    public String listar(Model model){

        model.addAttribute("pago", new Pago());
        model.addAttribute("listaPagos", service.listar());

        return "pago";
    }

    @PostMapping("/guardar")
    public String guardar(Pago pago){

        if(pago.getIdPago()==0){
            service.guardar(pago);
        }else{
            service.actualizar(pago);
        }

        return "redirect:/pago";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable int id, Model model){

        model.addAttribute("pago", service.buscar(id));
        model.addAttribute("listaPagos", service.listar());

        return "pago";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable int id){

        service.eliminar(id);

        return "redirect:/pago";
    }

    @GetMapping("/buscar")
    public String buscar(@RequestParam int id, Model model){

        model.addAttribute("pago", service.buscar(id));
        model.addAttribute("listaPagos", service.listar());

        return "pago";
    }

}