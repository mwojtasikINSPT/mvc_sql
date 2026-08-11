package mvc_sql.utils;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class ConsoleUtils {

    // Método para leer enteros de forma segura sin romper el programa
    public static int leerEntero(Scanner scanner, String mensaje) {
        // Usamos println en lugar de print para forzar el vaciado del búfer de pantalla
        System.out.println(mensaje);
        
        while (!scanner.hasNextInt()) {
            System.out.println("Error: Debe ingresar un número válido.");
            scanner.next(); // Limpia el valor incorrecto
            System.out.println(mensaje);
        }
        
        int numero = scanner.nextInt();
        scanner.nextLine(); // Limpia el salto de línea pendiente
        return numero;
    }

    
    public static LocalDate leerFecha(Scanner scanner, String mensaje) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate fecha = null;

        while (fecha == null) {
            System.out.println(mensaje + " (Formato AAAA-MM-DD):");
            String entrada = scanner.nextLine();

            // Si el usuario presiona enter por error y viene vacío, limpiamos
            if (entrada.trim().isEmpty()) {
                System.out.println("Error: La fecha no puede estar vacía.");
                continue;
            }

            try {
                // Intentamos parsear el texto a LocalDate
                fecha = LocalDate.parse(entrada, formatter);
            } catch (DateTimeParseException e) {
                System.out.println("Error: Formato inválido o fecha inexistente. Use el formato AAAA-MM-DD (ej: 2026-06-15).");
            }
        }
        return fecha;
    }
    
    // Método para imprimir títulos en mayúsculas con líneas decorativas
    public static void imprimirTitulo(String titulo) {
        String tituloMayus = titulo.toUpperCase();
        String linea = "=".repeat(tituloMayus.length() + 4); // Ajusta el largo del ==== al texto
        
        System.out.println("\n" + linea);
        System.out.println("  " + tituloMayus + "  ");
        System.out.println(linea);
    }
    
    
    // Método para imprimir menús de forma limpia y automática
    public static void mostrarMenu(String titulo, String... opciones) {
        imprimirTitulo(titulo);
        
        for (int i = 0; i < opciones.length; i++) {
            System.out.println((i + 1) + ". " + opciones[i]);
        }
        
        // La opción 0 siempre queda fija al final
        System.out.println("0. Salir"); 
    }
    
    // Método para imprimir subtítulos con formato estándar
    public static void mostrarSubtitulo(String subtitulo) {
        System.out.println("\n--- " + subtitulo.toUpperCase() + " ---");
    }
    
    /*
    public static void pausar(Scanner scanner) {
        System.out.println("\nPresione Enter para continuar...");
        scanner.nextLine();
    }

    public static void limpiarPantalla() {
        // Truco común para consola
        for (int i = 0; i < 50; i++) System.out.println();
    }
    */
}