package ar.edu.unlu.oca.modelo;

class CasillaLaberinto extends Casilla {

    CasillaLaberinto(int numero) {
        super(numero, "Laberinto");
    }

    @Override
    void aplicarEfecto(Jugador jugador, ContextoDeCasilla contexto) {
        contexto.saltarA(jugador, Tablero.CASILLA_SALIDA_DEL_LABERINTO, Evento.RETROCESO);
    }
}
