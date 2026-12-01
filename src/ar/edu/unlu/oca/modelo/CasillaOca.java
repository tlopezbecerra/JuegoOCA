package ar.edu.unlu.oca.modelo;

class CasillaOca extends Casilla {

    CasillaOca(int numero) {
        super(numero, "Oca");
    }

    @Override
    void aplicarEfecto(Jugador jugador, ContextoDeCasilla contexto) {
        int destino = contexto.buscarSiguienteOca(getNumero());
        contexto.saltarA(jugador, destino, Evento.SALTO_DE_OCA);
        if (destino == Tablero.CASILLA_FINAL) {
            contexto.evaluarCasillaActual(jugador);
        } else {
            contexto.permitirNuevaTirada();
        }
    }
}
