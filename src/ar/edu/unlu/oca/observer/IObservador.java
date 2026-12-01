package ar.edu.unlu.oca.observer;

public interface IObservador {

    void actualizar(IObservable origen, Object evento);
}
