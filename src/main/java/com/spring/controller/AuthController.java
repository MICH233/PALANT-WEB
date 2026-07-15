package com.spring.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.spring.model.entidad.Administrador;
import com.spring.service.AdministradorService;

@Controller
public class AuthController {

    @Autowired
    private AdministradorService service;

    @PostMapping("/login")
    public String login(@RequestParam String usuario,
                        @RequestParam String clave,
                        Model model){

        Administrador admin = service.login(usuario, clave);

        if(admin != null){

            return "redirect:/dashboard";

        }

        model.addAttribute("mensaje","Usuario o contraseña incorrectos");

        return "login";

    }

}