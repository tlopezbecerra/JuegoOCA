package ar.edu.unlu.oca.modelo;

import java.util.Random;

public class Dado {

    private static final int CARAS = 6;

    private final Random generador = new Random();

    public int lanzar() {
        return generador.nextInt(CARAS) + 1;
    }
}
