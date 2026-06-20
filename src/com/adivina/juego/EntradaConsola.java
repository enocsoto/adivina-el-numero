package com.adivina.juego;

import java.util.Scanner;

//Manejamr la entrada del usuario desde la consola.
public class EntradaConsola {

    private final Scanner scanner;

    public EntradaConsola() {
        this.scanner = new Scanner(System.in);
    }

    // Leer lo ingresado por el usuario.
    public String leerLinea() {
        return scanner.nextLine().trim();
    }

    //validacion, si el valor no es valido, solicita otro intento.
    public int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String entrada = leerLinea();

            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Debe ingresar un número entero.");
            }
        }
    }

    // Cerrar el recurso del scanner.
    public void cerrar() {
        scanner.close();
    }
}
