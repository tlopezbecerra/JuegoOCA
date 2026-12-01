package ar.edu.unlu.oca.app;

import ar.edu.unlu.oca.controller.Controlador;
import ar.edu.unlu.oca.modelo.JuegoOca;
import ar.edu.unlu.oca.view.IVista;
import ar.edu.unlu.oca.view.VistaConsola;

public class Principal {

    public static void main(String[] args) {
        JuegoOca juego = new JuegoOca();
        IVista vista = new VistaConsola();
        Controlador controlador = new Controlador(juego, vista);
        vista.setControlador(controlador);
        vista.iniciar();
    }
}
