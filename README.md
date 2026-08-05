# Store Jia Lia Hong - API REST

APIs RESTful para la gestion de clientes y facturacion electronica de la
empresa importadora de insumos medicos Store "Jia Lia Hong".

## Tecnologias utilizadas

- Java 21
- Spring Boot 4.1.0
- Spring Data JPA
- Base de datos H2 (en memoria)
- Bean Validation (jakarta.validation)
- Springdoc OpenAPI (Swagger UI)
- Maven

## Requisitos previos

- JDK 17 o superior instalado (probado con JDK 21/26)
- Maven (o usar el wrapper `mvnw` incluido, si aplica)
- IntelliJ IDEA (opcional, recomendado)

## Como ejecutar la aplicacion

### Opcion 1: desde IntelliJ IDEA
1. Abrir el proyecto como proyecto Maven (`File > Open` y seleccionar la carpeta).
2. Esperar a que IntelliJ descargue las dependencias.
3. Ejecutar la clase principal (la que tiene la anotacion `@SpringBootApplication`).

### Opcion 2: desde la linea de comandos
```bash
mvn clean install
mvn spring-boot:run
```

La aplicacion arranca en: `http://localhost:8080`

## Documentacion interactiva (Swagger)

Una vez levantada la aplicacion:
- Swagger UI: http://localhost:8080/swagger-ui.html
- OpenAPI JSON: http://localhost:8080/api-docs

## Consola de base de datos H2

- URL: http://localhost:8080/h2-console
- JDBC URL: `jdbc:h2:mem:jialiahongdb`
- Usuario: `sa`
- Password: (vacio)

## Endpoints principales

### Clientes (`/api/v1/clientes`)

| Metodo | Endpoint                            | Descripcion                             |
|--------|-------------------------------------|-----------------------------------------|
| POST   | `/api/v1/clientes`                  | Registrar un cliente                    |
| GET    | `/api/v1/clientes`                  | Consultar todos los clientes            |
| GET    | `/api/v1/clientes/{identificacion}` | Consultar un cliente por identificacion |
| GET    | `/api/v1/clientes/ciudad/{ciudad}`  | Consultar clientes por ciudad           |
| PUT    | `/api/v1/clientes/{identificacion}` | Actualizar un cliente                   |
| DELETE | `/api/v1/clientes/{identificacion}` | Eliminar un cliente                     |

Ejemplo de body para registrar un cliente:
```json
{
  "identificacion": "0912345678",
  "nombres": "Roberto",
  "apellidos": "Esponja",
  "correo": "bob.esponja@fondodebikini.com",
  "telefono": "0991234567",
  "direccion": "Piña de Fondo de Bikini 124",
  "ciudad": "Guayaquil"
}
```

### Facturacion (`/api/v1/facturas`)

| Metodo | Endpoint                                    | Descripcion                                        |
|--------|---------------------------------------------|----------------------------------------------------|
| POST   | `/api/v1/facturas`                          | Generar una factura (valida que el cliente exista) |
| GET    | `/api/v1/facturas`                          | Consultar todas las facturas                       |
| GET    | `/api/v1/facturas/{numeroFactura}`          | Consultar una factura por numero                   |
| GET    | `/api/v1/facturas/cliente/{identificacion}` | Consultar facturas de un cliente                   |

Ejemplo de body para generar una factura:
```json
{
  "numeroFactura": "001-001-000000123",
  "identificacionCliente": "0912345678",
  "subtotal": 150.00
}
```
El IVA (15%) y el total se calculan automaticamente en el servidor.

## Coleccion de Postman

En la carpeta `postman/` se incluye el archivo `store-jialiahong-postman-collection.json`
con la coleccion de pruebas para las APIs de Clientes y Facturacion, organizada en:

- **Clientes - Casos exitosos:** registro, consultas, actualizacion y eliminacion.
- **Clientes - Casos de error:** validacion de datos (400), duplicados (409) y
  recursos no encontrados (404).
- **Facturacion - Casos exitosos:** generacion y consulta de facturas.
- **Facturacion - Integracion entre servicios:** valida que no se pueda generar
  una factura para un cliente inexistente (404).

### Como importarla
1. Abrir Postman.
2. `Import` → seleccionar el archivo `postman/store-jialiahong-postman-collection.json`.
3. La coleccion incluye la variable `baseUrl` ya configurada como
   `http://localhost:8080/api/v1`, no requiere configuracion adicional.

## Notas de diseño

- Se utilizan DTOs separados de las entidades para no exponer la estructura
  interna de la base de datos y controlar exactamente que datos entran y
  salen de la API.
- Los montos monetarios usan `BigDecimal` (nunca `double`) para evitar
  errores de precision en operaciones aritmeticas.
- Antes de generar una factura, `FacturaService` valida a traves de
  `ClienteService` que el cliente exista; si no existe, se devuelve un
  HTTP 404 con un mensaje descriptivo.
- Manejo centralizado de errores mediante `@RestControllerAdvice`, con
  respuestas JSON consistentes para 400, 404, 409 y 500.