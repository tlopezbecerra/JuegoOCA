package ar.edu.unlu.oca.observer;

import java.util.ArrayList;
import java.util.List;

public abstract class Observable implements IObservable {

    private final List<IObservador> observadores = new ArrayList<>();

    @Override
    public void agregarObservador(IObservador observador) {
        if (!observadores.contains(observador)) {
            observadores.add(observador);
        }
    }

    @Override
    public void quitarObservador(IObservador observador) {
        observadores.remove(observador);
    }

    @Override
    public void notificarObservadores(Object evento) {
        for (IObservador observador : new ArrayList<>(observadores)) {
            observador.actualizar(this, evento);
        }
    }
}
