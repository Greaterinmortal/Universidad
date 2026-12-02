package tp.Examenes.SegundoParcial.Golf;

import java.util.Random;

public class Jugador extends Thread {
    
    private int id;
    private String letra;
    private int repeticiones;
    private Club club;

    public Jugador(int id, String letra, int reps, Club club) {
        this.id = id;
        this.letra = letra;
        this.repeticiones = reps;
        this.club = club;
    }

    @Override
    public void run() {
        int pelotas;
        int palos;

        Random azar = new Random();

        for (int i = 0; i < this.repeticiones; i++) {
            int cantidadVariable = azar.nextInt(4) + 2;

            if (this.letra.equals("e")) {
                pelotas = 1;
                palos = cantidadVariable;
            } else {
                pelotas = cantidadVariable;
                palos = 2;
            }

            Simulador.log(this.id + this.letra + "[" + pelotas + ", " + palos + "] reserva");
            try {
                club.reservar(pelotas, palos);
            } catch (InterruptedException e) {
                return;
            }

            try {
                Simulador.log(this.id + this.letra + "[" + pelotas + ", " + palos + "]" + " quiere jugar");
                Thread.sleep(Simulador.tiempoJuego());
            } catch (InterruptedException e) {
                return;
            } finally {
                Simulador.log(this.id + this.letra + "[" + pelotas + ", " + palos + "] devuelve");
                club.devolver(pelotas, palos);
            }

            try {
                Thread.sleep(Simulador.tiempoDescanso());
            } catch (InterruptedException e) {
                return;
            }
        }
    }
}
