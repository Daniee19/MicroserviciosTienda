package com.tienda.servicio_pedidos.controller;

import com.tienda.servicio_pedidos.service.IPedidoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    @Autowired
    IPedidoService pedidoService;

    @GetMapping("/crear/{idUsuario}")
    public ResponseEntity<String> crearPedido(@PathVariable Long idUsuario) {
        pedidoService.crearPedido(idUsuario);
        return ResponseEntity.ok("Pedido creado para el usuario " + idUsuario);
    }

}
