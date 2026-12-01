package ar.edu.unlu.oca.modelo;

class CasillaJardinDeLaOca extends Casilla {

    CasillaJardinDeLaOca(int numero) {
        super(numero, "Jardín de la Oca");
    }

    @Override
    void aplicarEfecto(Jugador jugador, ContextoDeCasilla contexto) {
        contexto.declararGanador(jugador);
    }
}
