package ar.edu.unlu.oca.modelo;

class CasillaPozo extends Casilla {

    CasillaPozo(int numero) {
        super(numero, "Pozo");
    }

    @Override
    void aplicarEfecto(Jugador jugador, ContextoDeCasilla contexto) {
        contexto.atrapar(jugador);
    }
}
