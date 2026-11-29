# AgroValle Connect
[![CI Pipeline](https://github.com/vidaljonier-debug/Taller-Agrovalle/actions/workflows/ci.yml/badge.svg)](https://github.com/vidaljonier-debug/Taller-Agrovalle/actions/workflows/ci.yml)
[![CD Pipeline](https://github.com/vidaljonier-debug/Taller-Agrovalle/actions/workflows/cd.yml/badge.svg)](https://github.com/vidaljonier-debug/Taller-Agrovalle/actions/workflows/cd.yml)
![Java](https://img.shields.io/badge/Java-17-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.3.4-brightgreen)
![Coverage](https://img.shields.io/badge/JaCoCo-81%25-brightgreen)

## Visión del producto

El Valle del Cauca tiene una alta vocación agrícola, pero la comercialización actual presenta
intermediación excesiva, falta de visibilidad de la oferta en tiempo real y ausencia de
trazabilidad y programación logística. **AgroValle Connect** es una aplicación web empresarial
que conecta directamente la oferta de las fincas del Valle del Cauca con la demanda comercial
urbana de Cali y sus alrededores, permitiendo publicar y consultar oferta agrícola, gestionar
pedidos y stock, y coordinar la logística y trazabilidad entre productores y compradores.

**Stack:** Java 17 · Spring Boot · PostgreSQL · Maven · GitHub Actions

## Integrantes del equipo

| Nombre | Rol en el equipo | Usuario GitHub |
|---|---|---|
| Jhonier Vidal | Líder Técnico / Desarrollo Backend y Arquitectura | [@vidaljonier-debug](https://github.com/vidaljonier-debug) |
| Valentina Torres Angulo | Gestión Ágil (Scrum/Kanban) y Documentación Funcional | [@torresangulovalentina-bit](https://github.com/torresangulovalentina-bit) |
| Jhon Deibis Mancilla | Desarrollo Backend, Pruebas (JUnit/JaCoCo) y CI/CD | [@jhonmancilla](https://github.com/jhonmancilla) |
| Carlos Jean | Modelado de Datos, Seguridad y Control de Calidad | [@jeancarlos015](https://github.com/jeancarlos015) |

## Módulos del sistema

1. **Productores y Ofertas:** Registro de fincas y publicación de lotes agrícolas disponibles.
2. **Catálogo y Búsqueda:** Consulta filtrada por producto, ubicación y disponibilidad.
3. **Pedidos y Stock:** Gestión de órdenes de compra y control transaccional de inventario.
4. **Logística y Trazabilidad:** Seguimiento de estados de entrega desde finca hasta destino.

## Arquitectura

Arquitectura por capas (MVC) implementada en Spring Boot:

`Controller → Service → Repository → Model/Entity`, con soporte de `DTO`, patrones `Factory` y `Observer`, y `Config/Security` (JWT).

## Estrategia de ramas: GitFlow

Se adopta **GitFlow** para separar desarrollo, correcciones y entregas de forma ordenada:

- **`main`**: código estable, listo para producción. Solo recibe merges desde `release/*` o `hotfix/*`.
- **`develop`**: rama de integración continua del equipo.
- **`feature/HU-XX`**: una rama por historia de usuario, creada desde `develop` y fusionada mediante Pull Request revisado por un par.
- **`release/*`**: estabilización de una entrega antes de pasar a `main`.
- **`bugfix/*` / `hotfix/*`**: correcciones sobre `develop` o urgentes sobre `main`.

```mermaid
gitGraph
   commit id: "init"
   branch develop
   checkout develop
   commit id: "setup proyecto"
   branch feature/HU-01
   checkout feature/HU-01
   commit id: "feat: registro agricultor"
   checkout develop
   merge feature/HU-01
   branch feature/HU-02
   checkout feature/HU-02
   commit id: "feat: publicar oferta"
   checkout develop
   merge feature/HU-02
   branch release/sprint-1
   checkout release/sprint-1
   commit id: "chore: estabilizacion"
   checkout main
   merge release/sprint-1 tag: "v0.1.0"
   checkout develop
   merge release/sprint-1

## Requisitos previos y configuración del entorno

- **Java JDK 17** (`JAVA_HOME` configurado)
- **PostgreSQL 14+** (base de datos `agrovalle` en el puerto `5432`)
- **Maven Wrapper incluido** (`./mvnw` en Linux/macOS o `mvnw.cmd` en Windows; no requiere instalación global de Maven)

### Variables de entorno

Copia la plantilla `.env.example` a `.env` en la raíz del proyecto y ajusta tus credenciales locales:

```bash
cp .env.example .env
