package com.tienda.servicio_pedidos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients // @EnableFeignClients le dice a Spring que busque interfaces con @FeignClient.
public class ServicioPedidosApplication {

	public static void main(String[] args) {
		SpringApplication.run(ServicioPedidosApplication.class, args);
	}

}
