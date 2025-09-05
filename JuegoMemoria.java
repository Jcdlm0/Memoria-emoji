/**
 CC2008 – POO
 05/09/2025
 Autor: Julio César de León Molina
 Descripción: Memoria emoji 
 Clase JuegoMemoria
*/
public class JuegoMemoria {
    private Jugador[] jugadores;
    private Tablero tablero;
    private int jugadorActual;
    private boolean enJuego;
    
    public JuegoMemoria(String nombre1, String nombre2, int tamañoTablero) {
        this.jugadores = new Jugador[2];
        this.jugadores[0] = new Jugador(nombre1);
        this.jugadores[1] = new Jugador(nombre2);
        this.tablero = new Tablero(tamañoTablero);
        this.jugadorActual = 0;
        this.enJuego = true;
    }
    
    
    public String getMensajeTurno() {
        return "Turno de: " + jugadores[jugadorActual].getNombre();
    }
    
    public String getTableroVisual() {
        return tablero.mostrarTablero();
    }
    
    public boolean validarPosicion(int fila, int columna) {
        if (fila < 0 || fila >= tablero.getTamaño() || columna < 0 || columna >= tablero.getTamaño()) {
            return false;
        }
        
        Ficha ficha = tablero.obtenerFicha(fila, columna);
        return ficha != null && !ficha.esEmparejada() && !ficha.esVisible();
    }
    
    public void revelarFicha(int fila, int columna) {
        tablero.revelarFicha(fila, columna);
    }
    
    public boolean verificarPareja(int fila1, int columna1, int fila2, int columna2) {
        Ficha ficha1 = tablero.obtenerFicha(fila1, columna1);
        Ficha ficha2 = tablero.obtenerFicha(fila2, columna2);
        
        if (tablero.sonPareja(ficha1, ficha2)) {
            ficha1.emparejar();
            ficha2.emparejar();
            jugadores[jugadorActual].incrementarPunto();
            tablero.reducirPares();
            return true;
        } else {
            tablero.ocultarFicha(fila1, columna1);
            tablero.ocultarFicha(fila2, columna2);
            cambiarTurno();
            return false;
        }
    }
    
    private void cambiarTurno() {
        jugadorActual = (jugadorActual + 1) % 2;
    }
    
    public String getResultados() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== JUEGO TERMINADO ===\n");
        sb.append("Puntuación final:\n");
        sb.append(jugadores[0].getNombre()).append(": ").append(jugadores[0].getPuntuacion()).append(" pares\n");
        sb.append(jugadores[1].getNombre()).append(": ").append(jugadores[1].getPuntuacion()).append(" pares\n");
        
        if (jugadores[0].getPuntuacion() > jugadores[1].getPuntuacion()) {
            sb.append("¡").append(jugadores[0].getNombre()).append(" es el ganador!");
        } else if (jugadores[1].getPuntuacion() > jugadores[0].getPuntuacion()) {
            sb.append("¡").append(jugadores[1].getNombre()).append(" es el ganador!");
        } else {
            sb.append("¡Empate!");
        }
        
        enJuego = false;
        return sb.toString();
    }
    
    public boolean estaEnJuego() {
        return enJuego && tablero.hayParesRestantes();
    }
    
    public boolean esTurnoJugador1() {
        return jugadorActual == 0;
    }
    
    public void finalizarJuego() {
        enJuego = false;
    }
}