package ar.edu.unlu.oca.modelo;

class CasillaCalavera extends Casilla {

    CasillaCalavera(int numero) {
        super(numero, "Calavera");
    }

    @Override
    void aplicarEfecto(Jugador jugador, ContextoDeCasilla contexto) {
        contexto.saltarA(jugador, Tablero.CASILLA_INICIAL, Evento.RETROCESO);
    }
}
