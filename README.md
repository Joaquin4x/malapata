# 🏇 Malapata

Aplicación web de apuestas hípicas. Un administrador organiza jornadas y carreras; los jugadores apuestan, y al finalizar cada carrera el sistema paga los premios y les avisa el resultado.

Proyecto académico de la carrera Analista en Tecnologías de la Información, Universidad ORT Uruguay (2026).

![Panel del jugador](docs/panel-jugador.png)

## Funcionalidades

**Administrador**
- Registrar jornadas y crear carreras con sus caballos.
- Abrir, cerrar y finalizar carreras, y asignar los dividendos.
- Ver por jornada lo apostado, lo pagado, las comisiones y el balance.

**Jugador**
- Ver las carreras disponibles y apostar con confirmación por contraseña.
- Consultar su saldo, sus apuestas y lo que ganó.
- Recibir un aviso cuando finaliza una carrera en la que apostó.

| Confirmar apuesta | Tablero del administrador |
|---|---|
| ![Confirmar apuesta](docs/confirmar-apuesta.png) | ![Tablero del administrador](docs/panel-admin.png) |

## Tecnologías

Java 25, Spring Boot 4 (Web MVC), Maven, JUnit 5, y HTML, CSS y JavaScript sin frameworks.

## Diseño

| Patrón | Dónde | Para qué |
|---|---|---|
| State | `EstadosCarrera` y sus subclases | Cada estado decide qué transiciones permite |
| Strategy | `Modalidad` y sus subclases | Cada tipo de apuesta calcula su costo y su premio |
| Observer | `ObservadorCarrera`, `Jugador` | Avisar a quienes apostaron cuando la carrera finaliza |
| Facade y Singleton | `Fachada` | Punto de entrada único a la lógica del dominio |
| Command | `Command`, `Commands` | El servidor le indica a la vista qué acción ejecutar |

Ciclo de vida de una carrera:

```mermaid
stateDiagram-v2
    [*] --> Definida
    Definida --> Abierta: abrir (mínimo 2 caballos)
    Abierta --> Estable: todos los caballos tienen dividendo
    Estable --> Cerrada: cerrar
    Cerrada --> Finalizada: finalizar con un ganador
    Finalizada --> [*]
```

Solo se puede apostar en las carreras del día que están en estado Estable.

| Modalidad | Costo | Premio |
|---|---|---|
| Simple | monto | monto × dividendo |
| Triple | monto × 1,5 | monto × dividendo × 2, o × 3 si el caballo reunió $100.000 o más |
| Super | monto × 2 | monto × dividendo × 3 si el dividendo es mayor a 2; si no, × 4 |

## Cómo ejecutarlo

Requiere JDK 25. Maven viene incluido con el wrapper.

```bash
./mvnw spring-boot:run        # Linux y macOS
mvnw.cmd spring-boot:run      # Windows
```

| Rol | Página | Usuario | Contraseña |
|---|---|---|---|
| Administrador | <http://localhost:8080/Login.html> | `admin` | `admin123` |
| Jugador | <http://localhost:8080/loginJugador.html> | `jugador1`, `jugador2`, `jugador3` | `pass1`, `pass2`, `pass3` |

Para usar los dos roles a la vez, abrí uno de ellos en una ventana de incógnito, porque comparten la sesión.

## Tests

```bash
./mvnw test                   # Linux y macOS
mvnw.cmd test                 # Windows
```

Cubren las transiciones de estado, los pagos de cada modalidad, las validaciones de apuestas y carreras, las notificaciones, el login y el acceso de administrador.

## Limitaciones

Es un proyecto de estudio, no apto para producción:
- Los datos están en memoria y se pierden al reiniciar.
- Las contraseñas se guardan sin cifrar y los usuarios son de prueba.
- Los montos usan `float`; un sistema real usaría `BigDecimal`.
