package com.tienda.servicio_pedidos.client;


import com.tienda.servicio_pedidos.dto.UsuarioDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

//Hacer operaciones en base a ese servicio
@FeignClient(name = "servicio-usuarios") // nombre registrado en Eureka
/**
 * Eureka registró los servicios, por eso entre ellas se pueden comunicar. (Para ello deben de estar corriendo el proyecto)
 */
public interface UsuarioClient {

    @GetMapping("/usuarios/{idUsuario}") // ruta expuesta por servicio-usuarios -> vamos a consumirlo esa api, como si estuviesemos en el servicio de usuarios
    UsuarioDTO obtenerUsuarioPorId(@PathVariable Long idUsuario);

}
