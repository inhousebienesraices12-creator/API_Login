package com.api.login.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.api.login.service.UsuarioService;



@RestController
@RequestMapping("/api")
public class UsuarioController {



    @Autowired
    private UsuarioService servicio;



    // Servicio de inicio de sesión
    @PostMapping("/login")
    public String login(

            @RequestParam String usuario,
            @RequestParam String contraseña

    ){


        return servicio.login(usuario, contraseña);


    }


}