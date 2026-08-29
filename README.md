# Laboratorio V - CreaciÃ³n de APIs REST con Spring Framework

Proyecto acadÃ©mico desarrollado con Spring Boot, Maven y Spring Web.

## TecnologÃ­as
- Java 21
- Spring Boot
- Spring Web
- Maven
- Postman
- Git / GitHub

## APIs
1. Productos - `/api/productos`
2. Estudiantes - `/api/estudiantes`
3. Libros - `/api/libros`
4. Empleados - `/api/empleados`
5. PelÃ­culas - `/api/peliculas`
6. Cursos - `/api/cursos`
7. VehÃ­culos - `/api/vehiculos`
8. Tareas - `/api/tareas`
9. Clientes - `/api/clientes`
10. Pedidos - `/api/pedidos`

Cada API implementa:
- GET todos
- GET por ID
- POST
- PUT
- PATCH
- DELETE

Los datos se almacenan en listas en memoria, segÃºn lo solicitado en el laboratorio.

## EjecuciÃ³n

Desde la carpeta del proyecto:

```powershell
mvnw.cmd spring-boot:run
```

Si no existe Maven Wrapper, se puede usar:

```powershell
mvn spring-boot:run
```

Servidor:
`http://localhost:8080`

## Postman

La colecciÃ³n se encuentra en:

`postman/APIs REST - LaboratorioV.postman_collection.json`

Importarla desde Postman y ejecutar las solicitudes.

## Autor

Antony Isaac LÃ³pez Guerra

