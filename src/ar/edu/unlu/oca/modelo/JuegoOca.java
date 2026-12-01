package ar.edu.unlu.oca.modelo;

import ar.edu.unlu.oca.observer.Observable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class JuegoOca extends Observable implements IJuego {

    private static final int MINIMO_DE_JUGADORES = 2;
    private static final int MAXIMO_DE_JUGADORES = ColorFicha.values().length;

    private final List<Jugador> jugadores = new ArrayList<>();
    private final Tablero tablero = new Tablero();
    private final Dado dado;
    private final ContextoDeCasilla contexto = new ContextoDeJuego();
    private int indiceDelJugadorEnTurno;
    private int ultimoValorDado;
    private boolean iniciada;
    private boolean tiradaExtra;
    private Jugador ganador;
    private Jugador jugadorLiberado;

    public JuegoOca() {
        this(new Dado());
    }

    public JuegoOca(Dado dado) {
        this.dado = dado;
    }

    public void agregarJugador(String nombre, ColorFicha color) {
        validarQueNoHayaComenzado();
        validarQueHayaLugar();
        validarDatosDelJugador(nombre, color);
        jugadores.add(new Jugador(nombre.trim(), color));
    }

    public void iniciarPartida() {
        validarQueNoHayaComenzado();
        validarCantidadDeJugadores();
        iniciada = true;
        indiceDelJugadorEnTurno = 0;
        notificarObservadores(Evento.INICIO_PARTIDA);
        notificarObservadores(Evento.CAMBIO_DE_TURNO);
    }

    public void jugarTurno() {
        validarQueLaPartidaEstaEnCurso();
        tiradaExtra = false;
        ultimoValorDado = dado.lanzar();
        notificarObservadores(Evento.TIRADA);
        avanzar(jugadorEnTurno(), ultimoValorDado);
        if (ganador == null && !tiradaExtra) {
            pasarAlSiguienteJugador();
        }
    }

    @Override
    public List<IJugador> getJugadores() {
        return Collections.unmodifiableList(jugadores);
    }

    @Override
    public IJugador getJugadorActual() {
        return jugadorEnTurno();
    }

    @Override
    public IJugador getJugadorLiberado() {
        return jugadorLiberado;
    }

    @Override
    public IJugador getGanador() {
        return ganador;
    }

    @Override
    public ICasilla getCasilla(int numero) {
        return tablero.obtenerCasilla(numero);
    }

    @Override
    public int getUltimoValorDado() {
        return ultimoValorDado;
    }

    @Override
    public boolean estaIniciada() {
        return iniciada;
    }

    @Override
    public boolean hayGanador() {
        return ganador != null;
    }

    @Override
    public boolean hayLugarParaMasJugadores() {
        return jugadores.size() < MAXIMO_DE_JUGADORES;
    }

    private Jugador jugadorEnTurno() {
        return jugadores.get(indiceDelJugadorEnTurno);
    }

    private void avanzar(Jugador jugador, int cantidad) {
        int destino = jugador.getPosicion() + cantidad;
        if (destino > Tablero.CASILLA_FINAL) {
            rebotar(jugador, destino);
        } else {
            colocar(jugador, destino, Evento.MOVIMIENTO);
        }
        resolverCasilla(jugador);
    }

    private void rebotar(Jugador jugador, int destinoSinRebote) {
        int exceso = destinoSinRebote - Tablero.CASILLA_FINAL;
        colocar(jugador, Tablero.CASILLA_FINAL - exceso, Evento.REBOTE);
    }

    private void colocar(Jugador jugador, int destino, Evento evento) {
        int origen = jugador.getPosicion();
        jugador.moverA(destino);
        notificarObservadores(evento);
        if (pasaPorEncimaDelPozo(origen, destino)) {
            liberarAtrapados(jugador);
        }
    }

    private boolean pasaPorEncimaDelPozo(int origen, int destino) {
        return origen < Tablero.CASILLA_POZO && destino > Tablero.CASILLA_POZO;
    }

    private void resolverCasilla(Jugador jugador) {
        tablero.obtenerCasilla(jugador.getPosicion()).aplicarEfecto(jugador, contexto);
    }

    private void liberarAtrapados(Jugador excepto) {
        for (Jugador jugador : jugadores) {
            if (jugador != excepto && jugador.estaAtrapado()) {
                liberar(jugador);
            }
        }
    }

    private void liberar(Jugador jugador) {
        jugador.liberar();
        jugadorLiberado = jugador;
        notificarObservadores(Evento.LIBERADO);
    }

    private void pasarAlSiguienteJugador() {
        do {
            indiceDelJugadorEnTurno = (indiceDelJugadorEnTurno + 1) % jugadores.size();
        } while (omitirTurnoSiCorresponde(jugadorEnTurno()));
        notificarObservadores(Evento.CAMBIO_DE_TURNO);
    }

    private boolean omitirTurnoSiCorresponde(Jugador jugador) {
        if (jugador.estaAtrapado()) {
            notificarObservadores(Evento.ATRAPADO);
            return true;
        }
        if (jugador.getTurnosPerdidos() > 0) {
            notificarObservadores(Evento.PENALIZACION);
            jugador.cumplirTurnoPerdido();
            return true;
        }
        return false;
    }

    private void validarQueNoHayaComenzado() {
        if (iniciada) {
            throw new JuegoException("La partida ya comenzó.");
        }
    }

    private void validarQueLaPartidaEstaEnCurso() {
        if (!iniciada) {
            throw new JuegoException("La partida todavía no comenzó.");
        }
        if (ganador != null) {
            throw new JuegoException("La partida ya terminó.");
        }
    }

    private void validarQueHayaLugar() {
        if (!hayLugarParaMasJugadores()) {
            throw new JuegoException("Ya se alcanzó el máximo de " + MAXIMO_DE_JUGADORES + " jugadores.");
        }
    }

    private void validarCantidadDeJugadores() {
        if (jugadores.size() < MINIMO_DE_JUGADORES) {
            throw new JuegoException("Se necesitan al menos " + MINIMO_DE_JUGADORES + " jugadores para comenzar.");
        }
    }

    private void validarDatosDelJugador(String nombre, ColorFicha color) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new JuegoException("El nombre del jugador no puede estar vacío.");
        }
        if (color == null) {
            throw new JuegoException("Hay que elegir un color de ficha.");
        }
        if (existeJugadorConNombre(nombre)) {
            throw new JuegoException("Ya existe un jugador llamado " + nombre.trim() + ".");
        }
        if (existeJugadorConColor(color)) {
            throw new JuegoException("El color " + color + " ya está en uso.");
        }
    }

    private boolean existeJugadorConNombre(String nombre) {
        return jugadores.stream().anyMatch(jugador -> jugador.getNombre().equalsIgnoreCase(nombre.trim()));
    }

    private boolean existeJugadorConColor(ColorFicha color) {
        return jugadores.stream().anyMatch(jugador -> jugador.getColor() == color);
    }

    private class ContextoDeJuego implements ContextoDeCasilla {

        @Override
        public int getValorDado() {
            return ultimoValorDado;
        }

        @Override
        public int buscarSiguienteOca(int desde) {
            return tablero.buscarSiguienteOca(desde);
        }

        @Override
        public void desplazar(Jugador jugador, int cantidad) {
            avanzar(jugador, cantidad);
        }

        @Override
        public void saltarA(Jugador jugador, int destino, Evento evento) {
            colocar(jugador, destino, evento);
        }

        @Override
        public void evaluarCasillaActual(Jugador jugador) {
            resolverCasilla(jugador);
        }

        @Override
        public void permitirNuevaTirada() {
            tiradaExtra = true;
        }

        @Override
        public void penalizar(Jugador jugador, int turnos) {
            jugador.perderTurnos(turnos);
            notificarObservadores(Evento.PENALIZACION);
        }

        @Override
        public void atrapar(Jugador jugador) {
            liberarAtrapados(jugador);
            jugador.atrapar();
            notificarObservadores(Evento.ATRAPADO);
        }

        @Override
        public void declararGanador(Jugador jugador) {
            ganador = jugador;
            notificarObservadores(Evento.VICTORIA);
        }
    }
}
