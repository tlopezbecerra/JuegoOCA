package ar.edu.unlu.oca.modelo;

import java.util.List;

public interface IJuego {

    List<IJugador> getJugadores();

    IJugador getJugadorActual();

    IJugador getJugadorLiberado();

    IJugador getGanador();

    ICasilla getCasilla(int numero);

    int getUltimoValorDado();

    boolean estaIniciada();

    boolean hayLugarParaMasJugadores();

    boolean hayGanador();
}
