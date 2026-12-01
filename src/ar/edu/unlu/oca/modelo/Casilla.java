package ar.edu.unlu.oca.modelo;

abstract class Casilla implements ICasilla {

    private final int numero;
    private final String nombre;

    Casilla(int numero, String nombre) {
        this.numero = numero;
        this.nombre = nombre;
    }

    @Override
    public int getNumero() {
        return numero;
    }

    @Override
    public String getNombre() {
        return nombre;
    }

    abstract void aplicarEfecto(Jugador jugador, ContextoDeCasilla contexto);
}
