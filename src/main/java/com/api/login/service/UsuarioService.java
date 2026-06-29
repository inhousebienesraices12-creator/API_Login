package com.api.login.service;


import org.springframework.stereotype.Service;

import com.api.login.model.Usuario;



@Service
public class UsuarioService {


    // Usuario de prueba
    private Usuario usuarioRegistrado =
            new Usuario("admin","12345");



    // Método que valida las credenciales
    public String login(String usuario, String contraseña){


        if(usuario.equals(usuarioRegistrado.getUsuario())
        &&
        contraseña.equals(usuarioRegistrado.getContraseña())){


            return "Autenticacion satisfactoria";


        }else{


            return "Error en la autenticacion";

        }


    }


}