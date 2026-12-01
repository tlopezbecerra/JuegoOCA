package ar.edu.unlu.oca.modelo;

public interface IJugador {

    String getNombre();

    ColorFicha getColor();

    int getPosicion();

    int getPosicionAnterior();

    int getTurnosPerdidos();

    boolean estaAtrapado();
}
