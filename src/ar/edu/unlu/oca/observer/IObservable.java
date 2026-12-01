package ar.edu.unlu.oca.observer;

public interface IObservable {

    void agregarObservador(IObservador observador);

    void quitarObservador(IObservador observador);

    void notificarObservadores(Object evento);
}
