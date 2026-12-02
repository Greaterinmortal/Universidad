package tp.Examenes.SegundoParcial.Golf;
public class Simulador {
    private static long tini=System.currentTimeMillis();
    private static java.util.Random rand= new java.util.Random();

    public static void main(String[] args) throws InterruptedException {
    // Complete aquí la simulación
        Club club = new Club(20, 20);
        Jugador[] jugadores = new Jugador[14];

        for (int i = 0; i < 7; i++) {
            jugadores[i] = new Jugador(i + 1, "e", 5, club);
        }

        for (int i = 7; i < jugadores.length; i++) {
            jugadores[i] = new Jugador(i + 1, "n", 5, club);
        }

        for (Jugador jugador : jugadores) {
            jugador.start();
        }

        for (Jugador jugador : jugadores) {
            jugador.join();
        }

        log("Termina Simulador.main");
    }

    // Muestra información en la pantalla
    public static void log(String message) {
        long cur=System.currentTimeMillis();
        String t= String.format("%6.1fs \033[1;33m%s\033[m\n", (cur-tini)/1000.0, message); 
        synchronized(System.out) {
            System.out.print(t);
        }
    }

    // Devuelve tiempo de juego en milisegundos
    public static int tiempoJuego() {
        return rand.nextInt(1000);
    }

    // Devuelve tiempo de descanso en milisegundos
    public static int tiempoDescanso() {
        return rand.nextInt(1000);
    }
}
