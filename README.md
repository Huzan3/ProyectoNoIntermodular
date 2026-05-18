# 🎮 GameManager - Sistema de Gestión de Videojuegos

**Autor:** Hugo Rodríguez
**Asignatura:** DAW 1 / Ampliación de Programación (MPO)
**Evaluación:** Tercera evaluación

---

## Descripción

Aplicación de escritorio en **Java + JavaFX** para gestionar tu colección personal de videojuegos.  
Permite registrar juegos, hacer seguimiento del estado, puntuarlos y registrar sesiones de juego.

---

## Tecnologías

- **Java 17**
- **JavaFX 21** — Interfaz gráfica
- **JDBC + PostgreSQL** — Persistencia en servidor local o remoto
- **Maven** — Gestión del proyecto
- **JavaDoc** — Documentación del código

---

## Arquitectura MVC

```
daw.code/
├── config/          → DatabaseConfig, DatabaseInitializer
├── controller/      → MainController, FormularioController, DetalleController
├── dao/             → Interfaces DAO (VideojuegoDAO, GeneroDAO, PartidaDAO)
│   └── impl/        → Implementaciones JDBC
├── exceptions/      → VideojuegoNotFoundException, DatabaseException
├── models/          → Videojuego, Genero, Partida
├── service/         → VideojuegoService, PartidaService
├── utils/           → AlertUtils, ViewLoader
└── AppMain.java     → Punto de entrada
```

---

## Requisitos

- **JDK 17** o superior
- **Maven 3.8+**
- **PostgreSQL** en ejecución, con base de datos `GameManager` (o ajusta URL/usuario/clave en `DatabaseConfig.java`)

---

## Ejecución

```bash
# Clonar / descomprimir el proyecto
cd GameManager

# Compilar y ejecutar con Maven
mvn javafx:run

# Generar JavaDoc
mvn javadoc:javadoc
```

Las tablas se crean automáticamente al primer arranque si no existen (ver `DatabaseInitializer`).

---

## Funcionalidades

- ✅ **CRUD completo** de videojuegos
- 🔍 **Búsqueda** por título
- 🎯 **Filtrado** por estado (Por jugar / En progreso / Completado / Abandonado)
- 📊 **Estadísticas** en tiempo real (total, completados, horas)
- 🎮 **Registro de partidas** (historial de sesiones de juego)
- ⚠️ **Validaciones** en formularios con mensajes de error descriptivos
- 🎨 **Tema oscuro** con diseño gaming

---

## Base de datos

El script SQL de referencia se encuentra en `database/videojuegos.sql`.  
La aplicación crea las tablas automáticamente al primer arranque.

**Tablas:**
- `generos` — Catálogo de géneros
- `videojuegos` — Colección principal
- `partidas` — Historial de sesiones de juego
