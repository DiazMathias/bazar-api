# 🛒 Bazar API

API REST para la gestión de un bazar: **productos**, **clientes** y **ventas**, con control de stock transaccional y reportes de ventas por fecha.

Desarrollada con **Spring Boot**, siguiendo una arquitectura en capas (Controller → Service → Repository) con DTOs, validaciones y manejo explícito de códigos HTTP.

![Java](https://img.shields.io/badge/Java-25-orange?logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.2-6DB33F?logo=springboot&logoColor=white)
![Spring Data JPA](https://img.shields.io/badge/Spring%20Data-JPA-6DB33F?logo=spring&logoColor=white)
![H2](https://img.shields.io/badge/DB-H2-blue)
![Maven](https://img.shields.io/badge/Build-Maven-C71A36?logo=apachemaven)

---

## 📌 Índice

- [Funcionalidades](#-funcionalidades)
- [Tecnologías](#-tecnologías)
- [Arquitectura](#-arquitectura)
- [Modelo de datos](#-modelo-de-datos)
- [Reglas de negocio](#-reglas-de-negocio)
- [Endpoints](#-endpoints)
- [Ejemplo de uso](#-ejemplo-de-uso)
- [Cómo ejecutarlo](#-cómo-ejecutarlo)
- [Autor](#-autor)

---

## ✨ Funcionalidades

- **CRUD completo** de productos, clientes y ventas.
- **Ventas con múltiples productos**: cada venta tiene una lista de detalles (producto, cantidad, precio unitario y subtotal).
- **Control de stock**: al registrar una venta se descuenta el stock de cada producto; si no alcanza, la operación se rechaza y **no se modifica nada** (rollback).
- **Edición de ventas consistente**: al editar una venta se devuelve el stock de los productos originales y se vuelve a descontar según los nuevos detalles.
- **Precio histórico**: cada detalle guarda el precio unitario del producto *al momento de la venta*, por lo que cambiar el precio de un producto no altera ventas pasadas.
- **Reportes**:
  - Productos con stock bajo (menos de 5 unidades).
  - Resumen de ventas de un día: monto total y cantidad de ventas.
  - Listado de productos de una venta.
- **Validación de datos de entrada** con Bean Validation y respuestas `400 Bad Request` ante datos inválidos.
- **DNI único** por cliente, con respuesta `409 Conflict` ante duplicados.

---

## 🛠 Tecnologías

| Tecnología | Uso |
|---|---|
| **Java 25** | Lenguaje |
| **Spring Boot 4.2** | Framework principal |
| **Spring Web MVC** | API REST |
| **Spring Data JPA / Hibernate** | Persistencia y mapeo objeto-relacional |
| **Jakarta Bean Validation** | Validación de DTOs (`@NotBlank`, `@NotNull`, `@Positive`, `@Valid` anidado…) |
| **H2 Database** | Base de datos en memoria |
| **Lombok** | Reducción de código repetitivo (getters, setters, constructores) |
| **Maven** | Gestión de dependencias y build |

---

## 🏗 Arquitectura

El proyecto está organizado en capas con responsabilidades bien separadas:

```
Cliente HTTP
    │
    ▼
Controller   → recibe la request, valida el DTO (@Valid) y define el código HTTP de respuesta
    │
    ▼
Service      → lógica de negocio (stock, totales, transacciones, errores 404/409)
    │
    ▼
Repository   → acceso a datos con Spring Data JPA
    │
    ▼
Base de datos (H2)
```

```
src/main/java/com/mathias/bazar_api
├── controller/     # Endpoints REST (Producto, Cliente, Venta)
├── dto/            # Objetos de entrada (RequestDTO) y salida (ResponseDTO) por entidad
│   ├── cliente/
│   ├── producto/
│   └── venta/
├── mapper/         # Conversión Entidad ⇄ DTO
├── model/          # Entidades JPA
├── repository/     # Interfaces JpaRepository (incluye query methods derivados)
└── service/        # Interfaces de servicio
    └── impl/       # Implementaciones con la lógica de negocio
```

**Decisiones de diseño destacables:**

- **DTOs de request y response separados**: las entidades JPA nunca se exponen directamente en la API. Así el cliente no puede enviar campos que no debería (como el `id` o el `totalVenta`) y la respuesta no depende de la estructura interna de la base.
- **Servicios definidos por interfaz** (`IProductoService`, etc.) e **inyección de dependencias por constructor**, lo que facilita el testeo y desacopla las capas.
- **Mappers dedicados** para centralizar la conversión entre entidades y DTOs.
- **`@Transactional`** en las operaciones que modifican varias entidades (crear y editar venta), garantizando atomicidad.
- **`BigDecimal`** para todos los montos, evitando errores de redondeo de `double`.
- **Rutas con expresiones regulares** (`/ventas/{id:\d+}` y `/ventas/{fecha:\d{4}-\d{2}-\d{2}}`) para que el mismo path base resuelva tanto búsqueda por id como por fecha sin ambigüedad.

---

## 🗂 Modelo de datos

```mermaid
erDiagram
    CLIENTE ||--o{ VENTA : realiza
    VENTA ||--|{ DETALLE_VENTA : contiene
    PRODUCTO ||--o{ DETALLE_VENTA : "se vende en"

    CLIENTE {
        Long idCliente PK
        String nombre
        String apellido
        String dni UK
    }
    PRODUCTO {
        Long idProducto PK
        String nombre
        String marca
        BigDecimal precioUnitario
        Integer cantidadDisponible
    }
    VENTA {
        Long idVenta PK
        LocalDate fechaVenta
        BigDecimal totalVenta
        Long idCliente FK
    }
    DETALLE_VENTA {
        Long idDetalleVenta PK
        Long idVenta FK
        Long idProducto FK
        Integer cantidad
        BigDecimal precioUnitario
    }
```

- `Venta` → `DetalleVenta` es una relación **bidireccional `@OneToMany` / `@ManyToOne`** con `cascade = ALL` y `orphanRemoval = true`: los detalles se guardan, actualizan y eliminan junto con su venta.
- La tabla intermedia `DetalleVenta` permite que una venta tenga varios productos, **cada uno con su propia cantidad y precio**.

---

## 📏 Reglas de negocio

| Regla | Comportamiento |
|---|---|
| La fecha de la venta | Se asigna automáticamente con la fecha actual. |
| El total de la venta | Se calcula en el servidor como la suma de los subtotales (`precioUnitario × cantidad`). |
| Stock insuficiente | `409 Conflict` y rollback completo: ningún stock queda modificado. |
| Cliente o producto inexistente | `404 Not Found`. |
| DNI de cliente repetido (al crear o editar) | `409 Conflict`. |
| Datos inválidos (campos vacíos, cantidades ≤ 0, precios negativos, venta sin detalles) | `400 Bad Request`. |
| Stock bajo | Un producto se considera faltante si tiene menos de 5 unidades. |

---

## 🔌 Endpoints

URL base: `http://localhost:8080`

### Productos

| Método | Endpoint | Descripción | Respuesta |
|---|---|---|---|
| `POST` | `/productos` | Crear un producto | `201` |
| `GET` | `/productos` | Listar todos los productos | `200` |
| `GET` | `/productos/{id}` | Buscar un producto por id | `200` / `404` |
| `PUT` | `/productos/{id}` | Editar un producto | `200` / `404` |
| `DELETE` | `/productos/{id}` | Eliminar un producto | `200` / `404` |
| `GET` | `/productos/falta_stock` | Productos con menos de 5 unidades | `200` |

### Clientes

| Método | Endpoint | Descripción | Respuesta |
|---|---|---|---|
| `POST` | `/clientes` | Crear un cliente | `201` / `409` |
| `GET` | `/clientes` | Listar todos los clientes | `200` |
| `GET` | `/clientes/{id}` | Buscar un cliente por id | `200` / `404` |
| `PUT` | `/clientes/{id}` | Editar un cliente | `200` / `404` / `409` |
| `DELETE` | `/clientes/{id}` | Eliminar un cliente | `200` / `404` |

### Ventas

| Método | Endpoint | Descripción | Respuesta |
|---|---|---|---|
| `POST` | `/ventas` | Registrar una venta (descuenta stock) | `201` / `404` / `409` |
| `GET` | `/ventas` | Listar todas las ventas | `200` |
| `GET` | `/ventas/{id}` | Buscar una venta por id | `200` / `404` |
| `PUT` | `/ventas/{id}` | Editar una venta (recalcula stock y total) | `200` / `404` / `409` |
| `DELETE` | `/ventas/{id}` | Eliminar una venta | `200` / `404` |
| `GET` | `/ventas/{id}/detalles` | Detalles (productos, cantidades y subtotales) de una venta | `200` / `404` |
| `GET` | `/ventas/{fecha}` | Resumen del día (`yyyy-MM-dd`): monto total y cantidad de ventas | `200` |

---

## 🚀 Ejemplo de uso

**1. Crear un producto**

```http
POST /productos
Content-Type: application/json

{
  "nombre": "Taza",
  "marca": "Cerámica Sur",
  "precioUnitario": 1500.00,
  "cantidadDisponible": 10
}
```

**2. Crear un cliente**

```http
POST /clientes
Content-Type: application/json

{
  "nombre": "Juan",
  "apellido": "Pérez",
  "dni": "40123456"
}
```

**3. Registrar una venta**

```http
POST /ventas
Content-Type: application/json

{
  "idCliente": 1,
  "detalles": [
    { "idProducto": 1, "cantidad": 2 }
  ]
}
```

Respuesta `201 Created`:

```json
{
  "idVenta": 1,
  "fechaVenta": "2026-12-12",
  "totalVenta": 3000.00,
  "cliente": {
    "idCliente": 1,
    "nombre": "Juan",
    "apellido": "Pérez",
    "dni": "40123456"
  },
  "detalles": [
    {
      "idProducto": 1,
      "nombreProducto": "Taza",
      "cantidad": 2,
      "precioUnitario": 1500.00,
      "subtotal": 3000.00
    }
  ]
}
```

El stock de la taza pasa de 10 a 8. Si se intentara vender una cantidad mayor al stock disponible, la API respondería `409 Conflict` sin modificar nada.

**4. Consultar el resumen del día**

```http
GET /ventas/2026-12-12
```

```json
{
  "fechaVenta": "2026-12-12",
  "montoTotal": 3000.00,
  "cantidadVentas": 1
}
```

---

## ▶ Cómo ejecutarlo

### Requisitos

- **JDK 25**
- No hace falta instalar Maven: el proyecto incluye el Maven Wrapper.

### Pasos

```bash
git clone https://github.com/DiazMathias/bazar-api.git
cd bazar-api

# Linux / macOS / Git Bash
./mvnw spring-boot:run

# Windows (CMD / PowerShell)
mvnw.cmd spring-boot:run
```

La API queda disponible en `http://localhost:8080`.

> La base de datos es **H2 en memoria**: no requiere configuración, pero los datos se pierden al reiniciar la aplicación.
> La consola de H2 está disponible en `http://localhost:8080/h2-console` (la URL JDBC se muestra en el log al iniciar).

Los endpoints se pueden probar con Postman, Insomnia o `curl`.

---

## 👤 Autor

**Mathias Diaz** — Desarrollador Java Backend

[![GitHub](https://img.shields.io/badge/GitHub-DiazMathias-181717?logo=github)](https://github.com/DiazMathias)
