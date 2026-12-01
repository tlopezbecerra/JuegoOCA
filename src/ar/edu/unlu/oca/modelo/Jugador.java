package ar.edu.unlu.oca.modelo;

class Jugador implements IJugador {

    private final String nombre;
    private final ColorFicha color;
    private int posicion;
    private int posicionAnterior;
    private int turnosPerdidos;
    private boolean atrapado;

    Jugador(String nombre, ColorFicha color) {
        this.nombre = nombre;
        this.color = color;
    }

    @Override
    public String getNombre() {
        return nombre;
    }

    @Override
    public ColorFicha getColor() {
        return color;
    }

    @Override
    public int getPosicion() {
        return posicion;
    }

    @Override
    public int getPosicionAnterior() {
        return posicionAnterior;
    }

    @Override
    public int getTurnosPerdidos() {
        return turnosPerdidos;
    }

    @Override
    public boolean estaAtrapado() {
        return atrapado;
    }

    void moverA(int destino) {
        posicionAnterior = posicion;
        posicion = destino;
    }

    void perderTurnos(int cantidad) {
        turnosPerdidos = cantidad;
    }

    void cumplirTurnoPerdido() {
        turnosPerdidos--;
    }

    void atrapar() {
        atrapado = true;
    }

    void liberar() {
        atrapado = false;
    }
}
