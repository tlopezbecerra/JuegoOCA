package ar.edu.unlu.oca.view;

import ar.edu.unlu.oca.controller.Controlador;
import ar.edu.unlu.oca.modelo.ICasilla;
import ar.edu.unlu.oca.modelo.IJugador;

import java.util.List;

public interface IVista {

    void setControlador(Controlador controlador);

    void iniciar();

    void mostrarInicioPartida(List<IJugador> jugadores);

    void mostrarTirada(IJugador jugador, int valor);

    void mostrarMovimiento(IJugador jugador, int origen, ICasilla destino);

    void mostrarRebote(IJugador jugador, int origen, int destino);

    void mostrarSaltoDeOca(IJugador jugador, int origen, int destino);

    void mostrarSaltoDePuente(IJugador jugador, int origen, int destino);

    void mostrarRetroceso(IJugador jugador, int origen, int destino);

    void mostrarPenalizacion(IJugador jugador);

    void mostrarAtrapado(IJugador jugador);

    void mostrarLiberacion(IJugador jugador);

    void mostrarCambioDeTurno(IJugador jugador);

    void mostrarVictoria(IJugador jugador);

    void mostrarError(String mensaje);
}
