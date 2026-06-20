package com.adivina.juego;

import java.util.Random;

 // Logica principal del juego.
public class JuegoAdivinaNumero {

    private final int rangoMinimo;
    private final int rangoMaximo;
    private final int intentosMaximos;
    private final Random generador;

    private int numeroSecreto;
    private int intentosRestantes;
    private boolean partidaActiva;

    //Crea el juego con la configuracion indicada
    public JuegoAdivinaNumero(int rangoMinimo, int rangoMaximo, int intentosMaximos) {
        this.rangoMinimo = rangoMinimo;
        this.rangoMaximo = rangoMaximo;
        this.intentosMaximos = intentosMaximos;
        this.generador = new Random();
        this.partidaActiva = false;
    }

    // Inicia una nueva partida
    public void iniciarPartida() {
    	//generar numero aleatorio
        numeroSecreto = generador.nextInt(rangoMaximo - rangoMinimo + 1) + rangoMinimo;
        //iniciar los intentos
        intentosRestantes = intentosMaximos;
        // boolean para validar partida activa
        partidaActiva = true;

        System.out.println();
        System.out.println("=== Nueva partida ===");
        System.out.println(
                "Adivina el numero entre " + rangoMinimo + " y " + rangoMaximo
                        + ". Tienes " + intentosMaximos + " intentos."
        );
    }

    //Procesar cada intento del jugador.
    public ResultadoIntento procesarIntento(int intento) {
        if (!partidaActiva) {
            return ResultadoIntento.PARTIDA_FINALIZADA;
        }

        if (intento < rangoMinimo || intento > rangoMaximo) {
            return ResultadoIntento.FUERA_DE_RANGO;
        }

        intentosRestantes--;

        if (intento == numeroSecreto) {
            partidaActiva = false;
            return ResultadoIntento.CORRECTO;
        }

        if (intento < numeroSecreto) {
            if (intentosRestantes == 0) {
                partidaActiva = false;
                return ResultadoIntento.DERROTA;
            }
            return ResultadoIntento.DEMASIADO_BAJO;
        }

        if (intentosRestantes == 0) {
            partidaActiva = false;
            return ResultadoIntento.DERROTA;
        }
        return ResultadoIntento.DEMASIADO_ALTO;
    }

    //intentos restantes
    public int getIntentosRestantes() {
        return intentosRestantes;
    }

    //numero secreto solo para mostrar al finalizar en derrota
    public int getNumeroSecreto() {
        return numeroSecreto;
    }

    // true si la partida sigue en curso
    public boolean isPartidaActiva() {
        return partidaActiva;
    }

    //Muestra el mensaje del intento
    public void mostrarMensajeResultado(ResultadoIntento resultado) {
        int intentosUsados = intentosMaximos - intentosRestantes;

        switch (resultado) {
            case CORRECTO -> {
                System.out.println();
                System.out.println("¡Felicidades! Has adivinado el numero correcto.");
                System.out.println(
                        "Victoria El numero era " + numeroSecreto
                                + ". Utilizaste " + intentosUsados + " intento(s)."
                );
            }
            case DEMASIADO_BAJO -> {
                System.out.println("Tu numero es demasiado BAJO.");
                System.out.println("Intentos restantes: " + intentosRestantes);
            }
            case DEMASIADO_ALTO -> {
                System.out.println("Tu numero es demasiado ALTO.");
                System.out.println("Intentos restantes: " + intentosRestantes);
            }
            case DERROTA -> {
                System.out.println();
                System.out.println("Se agotaron tus intentos.");
                System.out.println(
                        "Derrota El numero correcto era " + numeroSecreto
                                + ". Utilizaste " + intentosUsados + " intento(s)."
                );
            }
            case FUERA_DE_RANGO -> {
                System.out.println(
                        "El numero debe estar entre " + rangoMinimo + " y " + rangoMaximo
                                + ". No se descontó un intento."
                );
            }
            case PARTIDA_FINALIZADA -> {
                System.out.println("No hay una partida activa.");
            }
        }
    }

  // Ejecuta el ciclo completo de una partida.
    public void jugar(EntradaConsola entrada) {
        iniciarPartida();

        while (partidaActiva) {
            int intento = entrada.leerEntero("Ingresa tu intento: ");
            ResultadoIntento resultado = procesarIntento(intento);
            mostrarMensajeResultado(resultado);
        }
    }
}
