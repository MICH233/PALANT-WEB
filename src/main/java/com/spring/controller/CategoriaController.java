package com.spring.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.spring.model.entidad.Categoria;
import com.spring.service.CategoriaService;

@Controller
@RequestMapping("/categoria")
public class CategoriaController {

    @Autowired
    private CategoriaService service;

    @GetMapping
    public String listar(Model model){

        model.addAttribute("categoria", new Categoria());
        model.addAttribute("listaCategorias", service.listar());

        return "categoria";
    }

    @PostMapping("/guardar")
    public String guardar(Categoria categoria){

        if(categoria.getIdCategoria()==0){
            service.guardar(categoria);
        }else{
            service.actualizar(categoria);
        }

        return "redirect:/categoria";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable int id, Model model){

        model.addAttribute("categoria", service.buscar(id));
        model.addAttribute("listaCategorias", service.listar());

        return "categoria";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable int id){

        service.eliminar(id);

        return "redirect:/categoria";
    }

    @GetMapping("/buscar")
    public String buscar(@RequestParam int id, Model model){

        model.addAttribute("categoria", service.buscar(id));
        model.addAttribute("listaCategorias", service.listar());

        return "categoria";
    }

}