package com.tienda.servicio_usuarios.controller;

import com.tienda.servicio_usuarios.model.Usuario;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    @GetMapping("/{idUsuario}")
    public Usuario obtenerUsuarioPorId(@PathVariable Long idUsuario){
        return new Usuario(idUsuario, "Daniel", "daniel@gmail.com");
    }

}
