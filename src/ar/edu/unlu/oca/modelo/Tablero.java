package ar.edu.unlu.oca.modelo;

import java.util.Arrays;
import java.util.List;

class Tablero {

    static final int CASILLA_INICIAL = 1;
    static final int CASILLA_FINAL = 63;
    static final int CASILLA_POSADA = 19;
    static final int CASILLA_POZO = 31;
    static final int CASILLA_SALIDA_DEL_LABERINTO = 30;

    private static final int CASILLA_LABERINTO = 42;
    private static final int CASILLA_CARCEL = 56;
    private static final int CASILLA_CALAVERA = 58;
    private static final List<Integer> NUMEROS_DE_OCA =
            Arrays.asList(5, 9, 14, 18, 23, 27, 32, 36, 41, 45, 50, 54, 59);
    private static final List<Integer> NUMEROS_DE_PUENTE = Arrays.asList(6, 12);
    private static final List<Integer> NUMEROS_DE_DADOS = Arrays.asList(26, 53);

    private final Casilla[] casillas = new Casilla[CASILLA_FINAL + 1];

    Tablero() {
        for (int numero = CASILLA_INICIAL; numero <= CASILLA_FINAL; numero++) {
            casillas[numero] = crearCasilla(numero);
        }
    }

    Casilla obtenerCasilla(int numero) {
        if (numero < CASILLA_INICIAL || numero > CASILLA_FINAL) {
            throw new JuegoException("La casilla " + numero + " no existe.");
        }
        return casillas[numero];
    }

    int buscarSiguienteOca(int desde) {
        for (int numero : NUMEROS_DE_OCA) {
            if (numero > desde) {
                return numero;
            }
        }
        return CASILLA_FINAL;
    }

    private Casilla crearCasilla(int numero) {
        if (NUMEROS_DE_OCA.contains(numero)) {
            return new CasillaOca(numero);
        }
        if (NUMEROS_DE_PUENTE.contains(numero)) {
            return new CasillaPuente(numero);
        }
        if (NUMEROS_DE_DADOS.contains(numero)) {
            return new CasillaDados(numero);
        }
        return crearCasillaUnica(numero);
    }

    private Casilla crearCasillaUnica(int numero) {
        switch (numero) {
            case CASILLA_POSADA:
                return new CasillaPosada(numero);
            case CASILLA_POZO:
                return new CasillaPozo(numero);
            case CASILLA_LABERINTO:
                return new CasillaLaberinto(numero);
            case CASILLA_CARCEL:
                return new CasillaCarcel(numero);
            case CASILLA_CALAVERA:
                return new CasillaCalavera(numero);
            case CASILLA_FINAL:
                return new CasillaJardinDeLaOca(numero);
            default:
                return new CasillaNormal(numero);
        }
    }
}
