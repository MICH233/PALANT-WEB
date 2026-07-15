package com.spring.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.spring.service.BoletaService;

@Controller
public class BoletaController {

    @Autowired
    private BoletaService boletaService;

    @GetMapping("/boleta")
    public String boleta(Model model) {

        model.addAttribute("boleta", boletaService.buscarUltimaBoleta());

        return "boleta";
    }

}