/*
 CC2008 – POO
 05/09/2025
 Autor: Julio César de León Molina
 Descripción: Memoria emoji 
 Clase Tablero
*/
import java.util.Collections;
import java.util.ArrayList;
import java.util.List;

public class Tablero {
    private int tamaño;
    private Ficha[][] fichas;
    private String[] emojis = {"🐶", "🐱", "🐭", "🐹", "🐰", "🦊", "🐻", "🐼", "🐨", "🐯"};
    private int paresRestantes;
    
    public Tablero(int tamaño) {
        this.tamaño = tamaño;
        this.fichas = new Ficha[tamaño][tamaño];
        this.paresRestantes = (tamaño * tamaño) / 2;
        inicializar();
    }
    
    private void inicializar() {
        // Determinar cuántos emojis necesitamos
        int totalPares = (tamaño * tamaño) / 2;
        List<String> simbolos = new ArrayList<>();
        
        // Seleccionar emojis aleatorios
        for (int i = 0; i < totalPares; i++) {
            simbolos.add(emojis[i % emojis.length]);
            simbolos.add(emojis[i % emojis.length]); // Añadir el par
        }
        
        // Mezclar los símbolos
        Collections.shuffle(simbolos);
        
        // Colocar los símbolos en el tablero
        int index = 0;
        for (int i = 0; i < tamaño; i++) {
            for (int j = 0; j < tamaño; j++) {
                fichas[i][j] = new Ficha(simbolos.get(index), i, j);
                index++;
            }
        }
    }
    
    public Ficha obtenerFicha(int fila, int columna) {
        if (fila >= 0 && fila < tamaño && columna >= 0 && columna < tamaño) {
            return fichas[fila][columna];
        }
        return null;
    }
    
    public void revelarFicha(int fila, int columna) {
        Ficha ficha = obtenerFicha(fila, columna);
        if (ficha != null && !ficha.esEmparejada()) {
            ficha.revelar();
        }
    }
    
    public void ocultarFicha(int fila, int columna) {
        Ficha ficha = obtenerFicha(fila, columna);
        if (ficha != null && !ficha.esEmparejada()) {
            ficha.ocultar();
        }
    }
    
    public boolean sonPareja(Ficha ficha1, Ficha ficha2) {
        if (ficha1 != null && ficha2 != null && ficha1 != ficha2) {
            return ficha1.getSimbolo().equals(ficha2.getSimbolo());
        }
        return false;
    }
    
    public boolean hayParesRestantes() {
        return paresRestantes > 0;
    }
    
    public void reducirPares() {
        paresRestantes--;
    }
    
    public String mostrarTablero() {
        StringBuilder sb = new StringBuilder();
        
        // Encabezado con números de columnas
        sb.append("   ");
        for (int j = 0; j < tamaño; j++) {
            sb.append(" ").append(j).append("  ");
        }
        sb.append("\n");
        
        // Línea separadora
        sb.append("   ");
        for (int j = 0; j < tamaño; j++) {
            sb.append("----");
        }
        sb.append("\n");
        
        // Filas del tablero
        for (int i = 0; i < tamaño; i++) {
            sb.append(i).append(" |");
            for (int j = 0; j < tamaño; j++) {
                Ficha ficha = fichas[i][j];
                if (ficha.esVisible()) {
                    sb.append(" ").append(ficha.getSimbolo()).append(" ");
                } else {
                    sb.append(" ◻ ");
                }
                sb.append("|");
            }
            sb.append("\n");
            
            // Línea separadora entre filas
            sb.append("   ");
            for (int j = 0; j < tamaño; j++) {
                sb.append("----");
            }
            sb.append("\n");
        }
        
        return sb.toString();
    }
    
    public int getTamaño() {
        return tamaño;
    }
}