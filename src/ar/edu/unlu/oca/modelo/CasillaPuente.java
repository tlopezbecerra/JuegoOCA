package ar.edu.unlu.oca.modelo;

class CasillaPuente extends Casilla {

    private static final int TURNOS_PERDIDOS = 1;

    CasillaPuente(int numero) {
        super(numero, "Puente");
    }

    @Override
    void aplicarEfecto(Jugador jugador, ContextoDeCasilla contexto) {
        contexto.saltarA(jugador, Tablero.CASILLA_POSADA, Evento.SALTO_DE_PUENTE);
        contexto.penalizar(jugador, TURNOS_PERDIDOS);
    }
}
