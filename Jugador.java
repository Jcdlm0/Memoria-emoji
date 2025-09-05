/*
 CC2008 – POO
 05/09/2025
 Autor: Julio César de León Molina
 Descripción: Memoria emoji 
 Clase Jugador
*/
public class Jugador {
    private String nombre;
    private int puntuacion;
    
    public Jugador(String nombre) {
        this.nombre = nombre;
        this.puntuacion = 0;
    }
    
    public void incrementarPunto() {
        puntuacion++;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public int getPuntuacion() {
        return puntuacion;
    }
}