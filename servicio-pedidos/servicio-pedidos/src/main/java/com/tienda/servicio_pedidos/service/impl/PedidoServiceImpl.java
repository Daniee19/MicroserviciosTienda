package com.tienda.servicio_pedidos.service.impl;

import com.tienda.servicio_pedidos.client.UsuarioClient;
import com.tienda.servicio_pedidos.dto.UsuarioDTO;
import com.tienda.servicio_pedidos.service.IPedidoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PedidoServiceImpl implements IPedidoService {

    @Autowired
    UsuarioClient usuarioClient;

    @Override
    public void crearPedido(Long idUsuario) {
        UsuarioDTO usu = usuarioClient.obtenerUsuarioPorId(idUsuario);
        System.out.println("Creando pedido para: " + usu.getNombre());
    }
}
