package ar.edu.unlu.oca.modelo;

class CasillaDados extends Casilla {

    CasillaDados(int numero) {
        super(numero, "Dados");
    }

    @Override
    void aplicarEfecto(Jugador jugador, ContextoDeCasilla contexto) {
        contexto.desplazar(jugador, getNumero() + contexto.getValorDado());
    }
}
