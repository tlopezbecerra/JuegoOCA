package ar.edu.unlu.oca.modelo;

interface ContextoDeCasilla {

    int getValorDado();

    int buscarSiguienteOca(int desde);

    void desplazar(Jugador jugador, int cantidad);

    void saltarA(Jugador jugador, int destino, Evento evento);

    void evaluarCasillaActual(Jugador jugador);

    void permitirNuevaTirada();

    void penalizar(Jugador jugador, int turnos);

    void atrapar(Jugador jugador);

    void declararGanador(Jugador jugador);
}
