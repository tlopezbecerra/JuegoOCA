package ar.edu.unlu.oca.modelo;

class CasillaNormal extends Casilla {

    CasillaNormal(int numero) {
        super(numero, "Común");
    }

    @Override
    void aplicarEfecto(Jugador jugador, ContextoDeCasilla contexto) {
    }
}
