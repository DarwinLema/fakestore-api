# Práctica 6 — Consumo de FakeStore API con Spring Boot

Aplicación web en **Spring Boot**, **Thymeleaf** y **Bootstrap 5** que consume el endpoint externo `https://fakestoreapi.com/products` mediante `RestTemplate`, mapea los datos en un DTO (`ProductoApiDTO`) y genera un reporte tabular con cálculo automático de registros y suma total del catálogo.

## Arquitectura del proyecto
- `com.productos.ropa.dto.ProductoApiDTO` — Objeto de transferencia de datos para mapear el JSON de FakeStore API.
- `com.productos.ropa.service.FakeStoreService` — Servicio encargado de consultar la API REST y calcular la sumatoria de precios mediante Java Streams.
- `com.productos.ropa.controller.ProductoApiController` — Controlador MVC expuesto en `/reportes/reporte-api`.
- `src/main/resources/templates/reporte-api.html` — Vista dinámica con Thymeleaf y Bootstrap 5 con soporte de impresión (`window.print()`).

## Autor
**Dylan Aguilar** (`daguilarq@est.ups.edu.ec`)
