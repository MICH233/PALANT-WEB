package com.spring.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.spring.model.entidad.Producto;
import com.spring.service.ProductoService;

@Controller
@RequestMapping("/producto")
public class ProductoController {

    @Autowired
    private ProductoService service;

    @GetMapping
    public String listar(Model model){

        model.addAttribute("producto", new Producto());
        model.addAttribute("lista", service.listar());

        return "producto";
    }

    @PostMapping("/guardar")
    public String guardar(Producto producto){

        if(producto.getIdProducto()==0){
            service.guardar(producto);
        }else{
            service.actualizar(producto);
        }

        return "redirect:/producto";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable int id, Model model){

        model.addAttribute("producto", service.buscar(id));
        model.addAttribute("lista", service.listar());

        return "producto";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable int id){

        service.eliminar(id);

        return "redirect:/producto";
    }

    @GetMapping("/buscar")
    public String buscar(@RequestParam int id, Model model){

        model.addAttribute("producto", service.buscar(id));
        model.addAttribute("lista", service.listar());

        return "producto";
    }

    @GetMapping("/catalogo")
    public String catalogo(Model model){

        model.addAttribute("lista", service.listar());

        return "index";

    }
}