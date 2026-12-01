package ar.edu.unlu.oca.modelo;

class CasillaPosada extends Casilla {

    private static final int TURNOS_PERDIDOS = 1;

    CasillaPosada(int numero) {
        super(numero, "Posada");
    }

    @Override
    void aplicarEfecto(Jugador jugador, ContextoDeCasilla contexto) {
        contexto.penalizar(jugador, TURNOS_PERDIDOS);
    }
}
