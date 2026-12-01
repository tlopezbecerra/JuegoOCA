package ar.edu.unlu.oca.view;

import ar.edu.unlu.oca.controller.Controlador;
import ar.edu.unlu.oca.modelo.ColorFicha;
import ar.edu.unlu.oca.modelo.ICasilla;
import ar.edu.unlu.oca.modelo.IJugador;

import java.util.List;
import java.util.Scanner;

public class VistaConsola implements IVista {

    private static final int POSICION_DE_SALIDA = 0;

    private final Scanner teclado = new Scanner(System.in);
    private Controlador controlador;
    private IJugador jugadorEnTurno;
    private boolean partidaEnCurso;

    @Override
    public void setControlador(Controlador controlador) {
        this.controlador = controlador;
    }

    @Override
    public void iniciar() {
        imprimir("=== JUEGO DE LA OCA ===");
        registrarJugadores();
        jugar();
    }

    @Override
    public void mostrarInicioPartida(List<IJugador> jugadores) {
        partidaEnCurso = true;
        imprimir("");
        imprimir("¡Comienza la partida! Jugadores:");
        for (IJugador jugador : jugadores) {
            imprimir("  - " + jugador.getNombre() + " (" + jugador.getColor() + ")");
        }
    }

    @Override
    public void mostrarTirada(IJugador jugador, int valor) {
        imprimir(jugador.getNombre() + " sacó un " + valor + ".");
    }

    @Override
    public void mostrarMovimiento(IJugador jugador, int origen, ICasilla destino) {
        imprimir(jugador.getNombre() + " avanza de " + describirPosicion(origen)
                + " a la casilla " + destino.getNumero() + " (" + destino.getNombre() + ").");
    }

    @Override
    public void mostrarRebote(IJugador jugador, int origen, int destino) {
        imprimir(jugador.getNombre() + " se pasa de la meta y rebota: de " + describirPosicion(origen)
                + " a la casilla " + destino + ".");
    }

    @Override
    public void mostrarSaltoDeOca(IJugador jugador, int origen, int destino) {
        imprimir("¡De oca en oca! " + jugador.getNombre() + " salta de la casilla " + origen
                + " a la casilla " + destino + ".");
    }

    @Override
    public void mostrarSaltoDePuente(IJugador jugador, int origen, int destino) {
        imprimir(jugador.getNombre() + " cruza el puente de la casilla " + origen
                + " a la casilla " + destino + ".");
    }

    @Override
    public void mostrarRetroceso(IJugador jugador, int origen, int destino) {
        imprimir(jugador.getNombre() + " retrocede de la casilla " + origen + " a la casilla " + destino + ".");
    }

    @Override
    public void mostrarPenalizacion(IJugador jugador) {
        imprimir("Penalización: " + jugador.getNombre() + " pierde " + jugador.getTurnosPerdidos() + " turno(s).");
    }

    @Override
    public void mostrarAtrapado(IJugador jugador) {
        imprimir("El pozo retiene a " + jugador.getNombre() + ".");
    }

    @Override
    public void mostrarLiberacion(IJugador jugador) {
        imprimir(jugador.getNombre() + " sale del pozo.");
    }

    @Override
    public void mostrarCambioDeTurno(IJugador jugador) {
        jugadorEnTurno = jugador;
        imprimir("");
        imprimir("--- Turno de " + jugador.getNombre() + " (" + jugador.getColor() + ") ---");
    }

    @Override
    public void mostrarVictoria(IJugador jugador) {
        partidaEnCurso = false;
        imprimir("");
        imprimir("¡" + jugador.getNombre() + " llegó al Jardín de la Oca y gana la partida!");
    }

    @Override
    public void mostrarError(String mensaje) {
        imprimir("Error: " + mensaje);
    }

    private void registrarJugadores() {
        while (!partidaEnCurso) {
            if (controlador.hayLugarParaMasJugadores()) {
                solicitarJugador();
            } else {
                imprimir("Se alcanzó el máximo de jugadores.");
                controlador.iniciarPartida();
            }
        }
    }

    private void solicitarJugador() {
        String nombre = leerTexto("Nombre del jugador (ENTER vacío para comenzar la partida): ");
        if (nombre.isEmpty()) {
            controlador.iniciarPartida();
        } else {
            registrarJugador(nombre);
        }
    }

    private void registrarJugador(String nombre) {
        ColorFicha color = elegirColor();
        if (controlador.agregarJugador(nombre, color)) {
            imprimir("Jugador agregado: " + nombre + " (" + color + ")");
        }
    }

    private ColorFicha elegirColor() {
        ColorFicha[] colores = ColorFicha.values();
        imprimirColores(colores);
        int opcion = leerEntero("Elegí el color de la ficha: ");
        while (opcion < 1 || opcion > colores.length) {
            opcion = leerEntero("Opción inválida. Elegí el color de la ficha: ");
        }
        return colores[opcion - 1];
    }

    private void imprimirColores(ColorFicha[] colores) {
        for (int i = 0; i < colores.length; i++) {
            imprimir("  " + (i + 1) + ") " + colores[i]);
        }
    }

    private void jugar() {
        while (partidaEnCurso) {
            leerTexto("[" + jugadorEnTurno.getNombre() + "] presioná ENTER para tirar el dado...");
            controlador.tirarDado();
        }
    }

    private String describirPosicion(int posicion) {
        return posicion == POSICION_DE_SALIDA ? "la salida" : "la casilla " + posicion;
    }

    private int leerEntero(String mensaje) {
        String texto = leerTexto(mensaje);
        while (!texto.matches("\\d{1,3}")) {
            texto = leerTexto("Ingresá un número: ");
        }
        return Integer.parseInt(texto);
    }

    private String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return teclado.nextLine().trim();
    }

    private void imprimir(String mensaje) {
        System.out.println(mensaje);
    }
}
