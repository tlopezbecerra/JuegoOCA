package ar.edu.unlu.oca.modelo;

class CasillaCarcel extends Casilla {

    private static final int TURNOS_PERDIDOS = 2;

    CasillaCarcel(int numero) {
        super(numero, "Cárcel");
    }

    @Override
    void aplicarEfecto(Jugador jugador, ContextoDeCasilla contexto) {
        contexto.penalizar(jugador, TURNOS_PERDIDOS);
    }
}
