# ms-pedidos

Microservicio desarrollado con Spring Boot para la gestión de pedidos.

---

# Descripción

Este microservicio permite administrar pedidos mediante una API REST.

Funciones principales:

- Registrar pedidos
- Listar pedidos
- Buscar pedidos por ID
- Actualizar estado del pedido
- Eliminar pedidos

Cada pedido contiene:

- Cliente
- Correo del cliente
- Producto
- Cantidad
- Precio unitario
- Total calculado automáticamente
- Estado
- Fecha del pedido

---

# Tecnologías utilizadas

- Java 17
- Spring Boot 3
- Spring Web
- Spring Data JPA
- PostgreSQL
- Neon Database
- Docker
- Render
- Maven

---

# Arquitectura del proyecto

```txt
src/main/java/com/example/ms_pedidos
├── Controller
├── Service
├── Repository
├── Entity
├── Dto
└── Exception
Endpoints disponibles
Crear pedido
POST /api/pedidos
Ejemplo JSON
{
  "cliente": "Juan Perez",
  "correoCliente": "juan@email.com",
  "productoId": 1,
  "nombreProducto": "Laptop Lenovo",
  "cantidad": 2,
  "precioUnitario": 3500
}
Listar pedidos
GET /api/pedidos
Buscar pedido por ID
GET /api/pedidos/{id}
Actualizar estado
PATCH /api/pedidos/{id}/estado
Ejemplo JSON
{
  "estado": "PAGADO"
}
Eliminar pedido
DELETE /api/pedidos/{id}
Variables de entorno
DB_URL=
DB_USERNAME=
DB_PASSWORD=
PORT=8080
Configuración de base de datos

El proyecto utiliza PostgreSQL en Neon Database.

La configuración se realiza mediante variables de entorno para evitar exponer credenciales sensibles.

Ejecución local
Clonar repositorio
git clone URL_DEL_REPOSITORIO
Ingresar al proyecto
cd ms-pedidos
Ejecutar aplicación
mvn spring-boot:run

La aplicación iniciará en:

http://localhost:8080
Docker
Construir imagen Docker
docker build -t ms-pedidos .
Ejecutar contenedor
docker run -p 8080:8080 ms-pedidos
Despliegue en Render

Microservicio desplegado usando Render.

URL pública:https://ms-pedidos-vy7z.onrender.com/api/pedidos