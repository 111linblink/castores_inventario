# Evaluación Técnica

Sistema web de administración de inventario con roles **Administrador** y **Almacenista**, desarrollado
para la Evaluación Técnica de Programación.

## Datos relevantes del desarrollo

- **IDE utilizado:** IntelliJ IDEA (Community Edition) 2024.1
- **Lenguaje / versión:** Java 17
- **Framework:** Spring Boot 3.2.5 (MVC + Spring Security + Spring Data JPA + Thymeleaf)
- **DBMS utilizado y versión:** MySQL 8.0
- **Build tool:** Maven 3.9

## Estructura del repositorio

```
/SCRIPTS
  conocimientos SQL y diagrama 
  schema.sql             -> creación de tablas (roles, usuarios, productos, movimientos)
  seed_usuarios.sql       -> usuarios de prueba (admin y almacenista)
  consultas_1.5_1.7.sql   -> consultas SQL de la sección 1 (productos/ventas)
/src/main/java/...        -> código fuente (model, repository, service, controller, config)
/src/main/resources       -> application.properties y vistas Thymeleaf
pom.xml
```

## Modelo de datos

- `roles` (ADMINISTRADOR, ALMACENISTA)
- `usuarios` (FK a roles)
- `productos`
- `movimientos` (FK a productos y usuarios; tipo ENTRADA/SALIDA)

## Lista de pasos para correr la aplicación

1. **Instalar prerrequisitos:** JDK 17, Maven 3.9+, MySQL 8.0 corriendo localmente.

2. **Crear la base de datos** ejecutando en MySQL, en orden:
   ```
   SCRIPTS/schema.sql
   SCRIPTS/seed_usuarios.sql
   ```

3. **Configurar credenciales de BD** en `src/main/resources/application.properties`
   (usuario/password de tu MySQL local):
   ```
   spring.datasource.username=root
   spring.datasource.password=root
   ```

4. **Compilar y ejecutar:**
   ```bash
   mvn clean install
   mvn spring-boot:run
   ```

5. **Abrir en el navegador:** `http://localhost:8080/login`

6. **Credenciales de prueba:**
   | Rol            | Correo                 | Password     |
   |----------------|-------------------------|--------------|
   | Administrador  | admin@castores.com      | admin123     |
   | Almacenista    | almacen@castores.com    | almacen123   |

## Permisos por rol (implementados en `SecurityConfig`)

| Permiso                          | Administrador | Almacenista |
|-----------------------------------|:---:|:---:|
| Ver módulo inventario             | ✔ | ✔ |
| Agregar nuevos productos          | ✔ | ✘ |
| Aumentar inventario (entrada)     | ✔ | ✘ |
| Dar de baja / reactivar producto  | ✔ | ✘ |
| Ver módulo de salida de productos | ✘ | ✔ |
| Sacar inventario del almacén      | ✘ | ✔ |
| Ver módulo del histórico          | ✔ | ✘ |

## Reglas de negocio implementadas

- Al agregar un producto, la cantidad inicial siempre es `0` (se fuerza en `ProductoService`, sin importar
  lo que se envíe desde el formulario).
- La entrada de producto **solo suma**; una cantidad `<= 0` genera un mensaje de error.
- La baja de producto es **lógica** (cambia `estatus` a 0), no elimina el registro; se puede reactivar.
- La salida de producto valida que la cantidad solicitada **no exceda** el inventario disponible; si se
  intenta, se muestra un mensaje de error (`NegocioException`) y no se registra el movimiento.
- Cada movimiento de entrada/salida registra automáticamente **quién** lo hizo (usuario autenticado) y
  **cuándo** (fecha/hora del servidor).
- El histórico se puede filtrar por tipo de movimiento (`ENTRADA` / `SALIDA`) desde la URL
  `/historico?tipo=ENTRADA`.

## Conocimientos SQL y diagrama

Se encuentran dentro dentro de la carpeta SCRIPTS

**Ruta:** https://github.com/111linblink/castores_inventario/blob/main/SCRIPTS/conocimientos%20SQL%20y%20diagrama%20relacional.pdf

## Video de demostración

**Link:** https://drive.google.com/file/d/1jY5XNzq00W9VtIHOkoIsAav2BtFzF304/view?usp=sharing
