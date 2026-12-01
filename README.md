# Juego de la Oca — POO (UNLu)

En la consola se cargan de 2 a 6 jugadores (nombre y número de color), un `ENTER` vacío en el nombre inicia la partida y cada turno se juega presionando `ENTER`

## 1. Reglas del juego

- **Objetivo y avance:** Tablero de 63 casillas. Todos parten desde la salida (posición 0) y avanzan por turnos lanzando 1 dado (1 a 6). Gana el primero en llegar exacto a la casilla 63 (**Jardín de la Oca**); si se pasa, rebota retrocediendo el excedente.
- **Oca (5, 9, 14, 18, 23, 27, 32, 36, 41, 45, 50, 54, 59):** Salta a la siguiente Oca y vuelve a tirar. Desde la 59 salta a la 63 y gana.
- **Puente (6 y 12):** Salta a la Posada (19) y pierde 1 turno.
- **Posada (19):** Pierde 1 turno.
- **Dados (26 y 53):** Avanza `número de casilla + valor del dado` posiciones (con rebote si se pasa de 63).
- **Pozo (31):** Queda atrapado hasta que otro jugador pase por encima (desde `< 31` hacia `> 31`) o caiga en el 31 (tomando su lugar).
- **Laberinto (42):** Retrocede a la casilla 30.
- **Cárcel (56):** Pierde 2 turnos.
- **Calavera (58):** Vuelve a la casilla 1.

## 2. Mapa de paquetes

| Paquete | Contenido | Responsabilidad |
|---|---|---|
| `modelo` | `JuegoOca`, `Tablero`, `Jugador`, `Dado`, `Casilla` y 10 subclases, `ContextoDeCasilla`, `Evento`, `ColorFicha`, `JuegoException`, `IJuego`, `IJugador`, `ICasilla` | Toda la lógica y las reglas. No importa nada de `view` ni de `controller`. |
| `observer` | `IObservable`, `IObservador`, `Observable` | Patrón Observer propio. No depende de ningún otro paquete. |
| `controller` | `Controlador` | Intermedia: traduce acciones de la vista en llamadas al modelo y eventos del modelo en llamadas a la vista. |
| `view` | `IVista`, `VistaConsola` | Entrada y salida por consola. No tiene lógica de juego. |
| `app` | `Principal` | Crea las tres piezas y las conecta. |



## 3. Secuencia de un turno

```mermaid
sequenceDiagram
    actor U as Jugador
    participant V as VistaConsola
    participant C as Controlador
    participant M as JuegoOca
    participant K as Casilla

    U->>V: ENTER
    V->>C: tirarDado()
    C->>M: jugarTurno()
    M-->>C: actualizar(TIRADA)
    C->>M: getJugadorActual(), getUltimoValorDado()
    C->>V: mostrarTirada(jugador, valor)
    M-->>C: actualizar(MOVIMIENTO)
    C->>V: mostrarMovimiento(jugador, origen, casilla)
    M->>K: aplicarEfecto(jugador, contexto)
    K->>M: contexto.saltarA(...)
    M-->>C: actualizar(SALTO_DE_OCA)
    C->>V: mostrarSaltoDeOca(...)
    K->>M: contexto.permitirNuevaTirada()
    Note over M: tiradaExtra = true, no se pasa el turno y el mismo jugador vuelve a tirar
```


## 4. Dónde ocurre cada regla

| Regla | Dónde está |
|---|---|
| De 2 a 6 jugadores, nombres y colores únicos| `JuegoOca.validarDatosDelJugador` , `validarCantidadDeJugadores` y `validarQueHayaLugar` |
| Dado de 1 a 6 | `Dado.lanzar` |
| Turnos, orden y omisión de turnos | `JuegoOca.pasarAlSiguienteJugador` y `omitirTurnoSiCorresponde` |
| Rebote en la 63 | `JuegoOca.avanzar` y `rebotar` |
| Efecto de la casilla donde se termina | `JuegoOca.resolverCasilla`, que delega en `Casilla.aplicarEfecto` (polimorfismo) |
| Oca: siguiente Oca y volver a tirar | `CasillaOca`, `Tablero.buscarSiguienteOca` y el flag `tiradaExtra` de `JuegoOca` |
| Oca 59 → 63 y victoria | `CasillaOca` (llama a `evaluarCasillaActual`) y `CasillaJardinDeLaOca` |
| Puente: ir a la 19 y perder 1 turno | `CasillaPuente` |
| Posada: perder 1 turno | `CasillaPosada` |
| Pozo: atrapar y liberar | `CasillaPozo`, `JuegoOca.atrapar` (vía contexto), `liberarAtrapados` y `pasaPorEncimaDelPozo` |
| Laberinto: ir a la 30 | `CasillaLaberinto` |
| Dados: avanzar casilla + dado | `CasillaDados` |
| Cárcel: perder 2 turnos | `CasillaCarcel` |
| Calavera: ir a la 1 | `CasillaCalavera` |
| Victoria en la 63 | `CasillaJardinDeLaOca` |

No hay ningún `if` ni `switch` sobre el tipo de casilla en `JuegoOca`. El único `switch` está en `Tablero`, que solo **construye** las casillas.

## 5. Decisiones de diseño

- **Polimorfismo por casilla.** `Casilla` define `aplicarEfecto`; cada subclase implementa su regla. Agregar una casilla nueva es crear una subclase y una línea en `Tablero`.
- **`ContextoDeCasilla`.** Las casillas necesitan mover jugadores, penalizar o declarar un ganador, pero no deberían tener acceso a todo `JuegoOca`. Esta interfaz package-private les da solo esas operaciones, y la implementa una clase interna privada (`ContextoDeJuego`), así `JuegoOca` no expone esos métodos como públicos.
- **`EnumMap<Evento, Runnable>` en el controlador.** Es una tabla de despacho: evita un `switch` largo y cada manejador es un método corto. Agregar un evento es un `put` y un método.
- **`Observable` genérico.** Trabaja con `Object`, así `observer` no depende de `modelo` y se puede reutilizar.
- **`JuegoException` sin chequear.** El modelo valida y lanza; el controlador la atrapa y la muestra con `IVista.mostrarError`.
- **`Dado` inyectable.** `JuegoOca(Dado)` permite probar con valores fijos. El constructor sin parámetros usa un dado aleatorio.

## 6. Reglas implementadas

1. **Posición 0 = salida.** Los jugadores empiezan fuera del tablero y la primera tirada los ubica en la casilla 1 a 6.
2. **Dados (26 y 53):** avanza número de casilla + valor del dado posiciones desde esa casilla, aplicando rebote si se pasa de la 63.
3. **Pozo:** se libera al atrapado si otro jugador cae exacto en la 31 (el que cae queda atrapado) o si pasa por encima viniendo de una casilla menor a 31. Quien ya estaba más allá de la 31 no lo libera. Esto cubre también los saltos (por ejemplo Oca 27 → 32). Siempre hay a lo sumo un jugador atrapado, por eso no hay bloqueo posible.
4. **Saltos que no re-evalúan:** Oca, Puente, Laberinto y Calavera mueven al jugador sin aplicar el efecto de la casilla destino (la Oca 59 → 63 sí declara la victoria, y el Puente aplica él mismo el turno perdido de la Posada). En cambio, un avance por dado, por casilla Dados o por rebote **sí** evalúa la casilla donde termina.
5. **Turnos omitidos automáticamente.** Un jugador penalizado o atrapado no recibe el prompt: el modelo lo salta y notifica el evento correspondiente.
6. **`PENALIZACION` y `ATRAPADO` se notifican en dos momentos** (al asignarse y cada vez que se omite el turno). La vista muestra el estado actual (por ejemplo, turnos perdidos pendientes), por eso el mensaje sirve en ambos casos.
7. **Colores únicos:** son 6, por lo que la partida admite de 2 a 6 jugadores.

## 7. Diagramas de clases

### Diagrama general
![Diagrama de Clases](DiagramaClases.png)

### Arquitectura MVC y Observer
![Diagrama MVC](DiagramaMVC.png)

### Diagrama del Modelo
![Diagrama del Modelo](DiagramaModelo.png)


