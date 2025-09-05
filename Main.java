/*
 CC2008 – POO
 05/09/2025
 Autor: Julio César de León Molina
 Descripción: Memoria emoji 
 Clase Main
*/
import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static String nombreJugador1;
    private static String nombreJugador2;
    
    public static void main(String[] args) {
        boolean jugarOtraVez = true;
        
        while (jugarOtraVez) {
            System.out.println("=== JUEGO DE MEMORIA ===");
            
            // Solicitar nombres de jugadores
            System.out.print("Ingrese el nombre del Jugador 1: ");
            nombreJugador1 = scanner.nextLine();
            
            System.out.print("Ingrese el nombre del Jugador 2: ");
            nombreJugador2 = scanner.nextLine();
            
            // Solicitar tamaño del tablero
            int tamaño = solicitarTamañoTablero();
            
            // Crear juego (ya no llamamos a iniciarJuego)
            JuegoMemoria juego = new JuegoMemoria(nombreJugador1, nombreJugador2, tamaño);
            ejecutarJuego(juego);
            
            // Preguntar si desean jugar otra partida
            jugarOtraVez = deseaContinuar("¿Desean jugar otra partida? (s/n): ");
        }
        
        System.out.println("¡Gracias por jugar!");
        scanner.close();
    }
    
    private static void ejecutarJuego(JuegoMemoria juego) {
        while (juego.estaEnJuego()) {
            System.out.println(juego.getMensajeTurno());
            System.out.println(juego.getTableroVisual());
            
            // Seleccionar primera ficha
            int[] posicion1 = solicitarPosicion("Seleccione la primera ficha (fila columna): ", juego);
            juego.revelarFicha(posicion1[0], posicion1[1]);
            System.out.println(juego.getTableroVisual());
            
            // Seleccionar segunda ficha
            int[] posicion2 = solicitarPosicion("Seleccione la segunda ficha (fila columna): ", juego);
            
            // Verificar que no sea la misma posición
            while (posicion1[0] == posicion2[0] && posicion1[1] == posicion2[1]) {
                System.out.println("No puede seleccionar la misma casilla. Intente nuevamente.");
                posicion2 = solicitarPosicion("Seleccione la segunda ficha (fila columna): ", juego);
            }
            
            juego.revelarFicha(posicion2[0], posicion2[1]);
            System.out.println(juego.getTableroVisual());
            
            // Verificar si forman pareja
            if (juego.verificarPareja(posicion1[0], posicion1[1], posicion2[0], posicion2[1])) {
                System.out.println("¡Correcto! " + (juego.esTurnoJugador1() ? nombreJugador1 : nombreJugador2) + " encontró una pareja.");
            } else {
                System.out.println("No es una pareja. Turno para el siguiente jugador.");
                // Pausa para que los jugadores vean las fichas
                pausa(2000);
            }
        }
        
        // Mostrar resultados finales
        System.out.println(juego.getResultados());
    }
    
    // Los demás métodos permanecen igual...
    private static int solicitarTamañoTablero() {
        int tamaño = 0;
        boolean entradaValida = false;
        
        while (!entradaValida) {
            System.out.print("Ingrese el tamaño del tablero (4 o 6): ");
            if (scanner.hasNextInt()) {
                tamaño = scanner.nextInt();
                scanner.nextLine(); // Limpiar buffer
                
                if (tamaño == 4 || tamaño == 6) {
                    entradaValida = true;
                } else {
                    System.out.println("Por favor, ingrese 4 o 6.");
                }
            } else {
                System.out.println("Por favor, ingrese un número válido.");
                scanner.nextLine(); // Limpiar entrada inválida
            }
        }
        
        return tamaño;
    }
    
    private static int[] solicitarPosicion(String mensaje, JuegoMemoria juego) {
        int[] posicion = new int[2];
        boolean entradaValida = false;
        
        while (!entradaValida) {
            System.out.print(mensaje);
            if (scanner.hasNextInt()) {
                posicion[0] = scanner.nextInt();
                if (scanner.hasNextInt()) {
                    posicion[1] = scanner.nextInt();
                    scanner.nextLine(); // Limpiar buffer
                    
                    if (juego.validarPosicion(posicion[0], posicion[1])) {
                        entradaValida = true;
                    } else {
                        System.out.println("Posición inválida o ficha ya descubierta. Intente nuevamente.");
                    }
                } else {
                    System.out.println("Por favor, ingrese dos números separados por espacio.");
                    scanner.nextLine(); // Limpiar entrada inválida
                }
            } else {
                System.out.println("Por favor, ingrese números válidos.");
                scanner.nextLine(); // Limpiar entrada inválida
            }
        }
        
        return posicion;
    }
    
    private static boolean deseaContinuar(String mensaje) {
        System.out.print(mensaje);
        String respuesta = scanner.nextLine().toLowerCase();
        return respuesta.equals("s") || respuesta.equals("si");
    }
    
    private static void pausa(int milisegundos) {
        try {
            Thread.sleep(milisegundos);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}