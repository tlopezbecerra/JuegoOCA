package ar.edu.unlu.oca.controller;

import ar.edu.unlu.oca.modelo.ColorFicha;
import ar.edu.unlu.oca.modelo.Evento;
import ar.edu.unlu.oca.modelo.IJugador;
import ar.edu.unlu.oca.modelo.JuegoException;
import ar.edu.unlu.oca.modelo.JuegoOca;
import ar.edu.unlu.oca.observer.IObservable;
import ar.edu.unlu.oca.observer.IObservador;
import ar.edu.unlu.oca.view.IVista;

import java.util.EnumMap;
import java.util.Map;

public class Controlador implements IObservador {

    private final JuegoOca juego;
    private final IVista vista;
    private final Map<Evento, Runnable> manejadores = new EnumMap<>(Evento.class);

    public Controlador(JuegoOca juego, IVista vista) {
        this.juego = juego;
        this.vista = vista;
        registrarManejadores();
        this.juego.agregarObservador(this);
    }

    public boolean agregarJugador(String nombre, ColorFicha color) {
        try {
            juego.agregarJugador(nombre, color);
            return true;
        } catch (JuegoException excepcion) {
            vista.mostrarError(excepcion.getMessage());
            return false;
        }
    }

    public boolean hayLugarParaMasJugadores() {
        return juego.hayLugarParaMasJugadores();
    }

    public void iniciarPartida() {
        try {
            juego.iniciarPartida();
        } catch (JuegoException excepcion) {
            vista.mostrarError(excepcion.getMessage());
        }
    }

    public void tirarDado() {
        try {
            juego.jugarTurno();
        } catch (JuegoException excepcion) {
            vista.mostrarError(excepcion.getMessage());
        }
    }

    @Override
    public void actualizar(IObservable origen, Object evento) {
        Runnable manejador = manejadores.get(evento);
        if (manejador != null) {
            manejador.run();
        }
    }

    private void registrarManejadores() {
        manejadores.put(Evento.INICIO_PARTIDA, this::informarInicioPartida);
        manejadores.put(Evento.TIRADA, this::informarTirada);
        manejadores.put(Evento.MOVIMIENTO, this::informarMovimiento);
        manejadores.put(Evento.REBOTE, this::informarRebote);
        manejadores.put(Evento.SALTO_DE_OCA, this::informarSaltoDeOca);
        manejadores.put(Evento.SALTO_DE_PUENTE, this::informarSaltoDePuente);
        manejadores.put(Evento.RETROCESO, this::informarRetroceso);
        manejadores.put(Evento.PENALIZACION, this::informarPenalizacion);
        manejadores.put(Evento.ATRAPADO, this::informarAtrapado);
        manejadores.put(Evento.LIBERADO, this::informarLiberacion);
        manejadores.put(Evento.CAMBIO_DE_TURNO, this::informarCambioDeTurno);
        manejadores.put(Evento.VICTORIA, this::informarVictoria);
    }

    private void informarInicioPartida() {
        vista.mostrarInicioPartida(juego.getJugadores());
    }

    private void informarTirada() {
        vista.mostrarTirada(juego.getJugadorActual(), juego.getUltimoValorDado());
    }

    private void informarMovimiento() {
        IJugador jugador = juego.getJugadorActual();
        vista.mostrarMovimiento(jugador, jugador.getPosicionAnterior(), juego.getCasilla(jugador.getPosicion()));
    }

    private void informarRebote() {
        IJugador jugador = juego.getJugadorActual();
        vista.mostrarRebote(jugador, jugador.getPosicionAnterior(), jugador.getPosicion());
    }

    private void informarSaltoDeOca() {
        IJugador jugador = juego.getJugadorActual();
        vista.mostrarSaltoDeOca(jugador, jugador.getPosicionAnterior(), jugador.getPosicion());
    }

    private void informarSaltoDePuente() {
        IJugador jugador = juego.getJugadorActual();
        vista.mostrarSaltoDePuente(jugador, jugador.getPosicionAnterior(), jugador.getPosicion());
    }

    private void informarRetroceso() {
        IJugador jugador = juego.getJugadorActual();
        vista.mostrarRetroceso(jugador, jugador.getPosicionAnterior(), jugador.getPosicion());
    }

    private void informarPenalizacion() {
        vista.mostrarPenalizacion(juego.getJugadorActual());
    }

    private void informarAtrapado() {
        vista.mostrarAtrapado(juego.getJugadorActual());
    }

    private void informarLiberacion() {
        vista.mostrarLiberacion(juego.getJugadorLiberado());
    }

    private void informarCambioDeTurno() {
        vista.mostrarCambioDeTurno(juego.getJugadorActual());
    }

    private void informarVictoria() {
        vista.mostrarVictoria(juego.getGanador());
    }
}
