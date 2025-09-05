
public class Ficha {
    private String simbolo;
    private boolean visible;
    private boolean emparejada;
    private int fila;
    private int columna;
    
    public Ficha(String simbolo, int fila, int columna) {
        this.simbolo = simbolo;
        this.visible = false;
        this.emparejada = false;
        this.fila = fila;
        this.columna = columna;
    }
    
    public String getSimbolo() {
        return simbolo;
    }
    
    public boolean esVisible() {
        return visible;
    }
    
    public boolean esEmparejada() {
        return emparejada;
    }
    
    public void revelar() {
        visible = true;
    }
    
    public void ocultar() {
        if (!emparejada) {
            visible = false;
        }
    }
    
    public void emparejar() {
        emparejada = true;
        visible = true;
    }
    
    public int getFila() {
        return fila;
    }
    
    public int getColumna() {
        return columna;
    }
}