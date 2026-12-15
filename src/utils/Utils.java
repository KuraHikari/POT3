package utils;

import java.util.Scanner;

// Esta clase reúne utilidades generales de apoyo para la interacción por consola.
public class Utils {

    // Pausa la ejecución hasta que el usuario pulse Enter.
    public static void pulsaParaContinuar() {
        System.out.print("  Pulsa para continuar... ");
        new Scanner(System.in).nextLine();
        System.out.println();
    }

    // Muestra una animación sencilla de carga por consola.
    public static void cargando() {
        System.out.print("      Cargando ");
        for (int i = 0; i < 4; i++) {
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.print(". ");
        }
        System.out.println();
    }

    // Muestra una animación breve para indicar la salida del programa.
    public static void saliendo() {
        System.out.print("      Saliendo ");
        for (int i = 0; i < 4; i++) {
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.print(". ");
        }
        System.out.println();
    }

    // Muestra una animación al cerrar la sesión del usuario.
    public static void cerrandoSesion() {
        System.out.print("      Cerrando sesión ");
        for (int i = 0; i < 4; i++) {
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.print(". ");
        }
        System.out.println();
    }

    // Muestra una animación cuando la aplicación vuelve al menú anterior.
    public static void volviendo() {
        System.out.print("      Volviendo ");
        for (int i = 0; i < 4; i++) {
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.print(". ");
        }
        System.out.println();
    }

    // Simula una limpieza de pantalla imprimiendo múltiples saltos de línea.
    public static void limpiaPantalla() {
        for (int i = 0; i < 100; i++) {
            System.out.println();
        }
    }

    // Muestra un mensaje común de confirmación cuando un dato se modifica correctamente.
    public static void mensajeDatoModificado() {
        System.out.println("            · EL DATO HA SIDO MODIFICADO CON ÉXITO ·");
    }

    // Sustituye una clave por asteriscos para no mostrarla en claro por pantalla.
    public static String claveAsteriscos(String clave) {
        if (clave == null) return "";
        return "*".repeat(clave.length());
    }

    // Genera un número aleatorio sencillo dentro del rango utilizado por la aplicación.
    public static int numeroAleatorio(){
        return (int) (Math.random()*100000) + 1;
    }

}
