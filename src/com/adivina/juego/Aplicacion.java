package com.adivina.juego;

//Aplicacion de consola con menu de opciones.
public class Aplicacion {

    private final EntradaConsola entrada;
    private final JuegoAdivinaNumero juego;


    public Aplicacion() {
    	// entrada principal
        this.entrada = new EntradaConsola();
        this.juego = new JuegoAdivinaNumero(
                ConfiguracionJuego.RANGO_MINIMO,
                ConfiguracionJuego.RANGO_MAXIMO,
                ConfiguracionJuego.INTENTOS_MAXIMOS
        );
    }

    // Ejecuta el bucle principal del menu hasta que el usuario elija salir.
    public void ejecutar() {
        boolean continuar = true;

        System.out.println("============================");
        System.out.println("    ADIVINAR EL NUMERO");
        System.out.println("============================");

        while (continuar) {
            mostrarMenu();
            int opcion = entrada.leerEntero("Seleccione una opcion: ");

            switch (opcion) {
                case 1 -> jugar();
                case 2 -> {
                    continuar = false;
                    System.out.println("Gracias por jugar");
                    System.out.println("Desarrollado Por: Enoc Soto");
                }
                default -> System.out.println("Opcion no valida. Intente nuevamente.");
            }

            if (continuar) {
                System.out.println();
            }
        }

        entrada.cerrar();
    }

    // menu principal.
    private void mostrarMenu() {
        System.out.println();
        System.out.println("--- MENU PRINCIPAL ---");
        System.out.println("1. Jugar");
        System.out.println("2. Salir");
    }

    //Iniciar una partida y ofrecer jugar de nuevo.
    private void jugar() {
        boolean jugarOtraVez = true;

        while (jugarOtraVez) {
            juego.jugar(entrada);

            int respuesta;
            while (true) {
                respuesta = entrada.leerEntero("¿Desea jugar una vez mas? (1 = Si, 0 = No): ");
                if (respuesta == 1 || respuesta == 0) {
                    break;
                } else {
                    System.out.println("Opcion no valida. Solo puedes elegir el numero 1 (Si) o el 0 (No).");
                }
            }

            jugarOtraVez = respuesta == 1;
        }
    }

}
