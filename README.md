# Microservicios Tienda - Proyecto de Práctica

Este proyecto es una práctica de **Arquitectura de Microservicios** con **Spring Boot**, **Eureka Server**, y **Feign Client**.  
Permite simular el registro de pedidos realizados por usuarios, demostrando comunicación entre servicios mediante **Eureka Discovery** y **REST interno (Feign)**.

---

## 🧩 Estructura del Proyecto

```
microservicios-tienda/
├── eureka-server/
│   └── Servidor de registro de servicios (Discovery Server)
│
├── servicio-usuarios/
│   └── Expone endpoints REST para gestionar usuarios.
│
└── servicio-pedidos/
    └── Consume el servicio de usuarios a través de Feign Client.
```

---

## ⚙️ Tecnologías utilizadas

- **Java 17**
- **Spring Boot 3.4.x**
- **Spring Cloud 2024.0.0 ("Leyton")**
- **Eureka Server & Eureka Client**
- **Feign Client**
- **Maven**
- **IntelliJ IDEA**

---

## 🚀 Ejecución del Proyecto

1. **Clonar el repositorio:**
   ```bash
   git clone https://github.com/Daniee19/MicroserviciosTienda.git
   cd MicroserviciosTienda
   ```

2. **Iniciar el servidor Eureka:**
   ```bash
   cd eureka-server
   mvn spring-boot:run
   ```
   Accede a: [http://localhost:8761](http://localhost:8761)

3. **Iniciar los servicios clientes:**
   - `servicio-usuarios`
   - `servicio-pedidos`

   Cada uno se registrará automáticamente en **Eureka Server**.

---

## 🧭 Comunicación entre servicios

- `servicio-usuarios` expone:
  ```http
  GET /usuarios/{idUsuario}
  ```

- `servicio-pedidos` consume ese endpoint vía **Feign**:
  ```java
  @FeignClient(name = "servicio-usuarios")
  public interface UsuarioClient {
      @GetMapping("/usuarios/{idUsuario}")
      UsuarioDTO obtenerUsuarioPorId(@PathVariable Long idUsuario);
  }
  ```

  Luego, desde su servicio:
  ```java
  public void crearPedido(Long idUsuario) {
      UsuarioDTO usuario = usuarioClient.obtenerUsuarioPorId(idUsuario);
      System.out.println("Creando pedido para: " + usuario.getNombre());
  }
  ```

---

## 📦 Endpoints de ejemplo

### Servicio de usuarios
```
GET http://localhost:8001/usuarios/1
```
_Retorna información de un usuario._

### Servicio de pedidos
```
GET http://localhost:8002/pedidos/crear/1
```
_Crea un pedido para el usuario con ID 1 (usando Feign)._

---

## 🧰 Notas técnicas

- El **Eureka Server** tiene desactivado el registro de otros servidores:
  ```properties
  eureka.client.fetch-registry=false
  eureka.client.register-with-eureka=false
  ```

- Los servicios clientes apuntan a él:
  ```properties
  eureka.client.service-url.defaultZone=http://localhost:8761/eureka
  ```

- El proyecto padre (`pom.xml`) centraliza versiones de Spring Boot y Spring Cloud mediante `dependencyManagement`.

---

## 🧠 Próximos pasos

- Añadir base de datos a `servicio-usuarios`.
- Implementar persistencia de pedidos.
- Añadir Gateway API y Config Server.
- Desplegar en contenedores con **Docker Compose**.

---

📌 **Autor:** Daniel Castañeda  
📅 **Última actualización:** Noviembre 2025