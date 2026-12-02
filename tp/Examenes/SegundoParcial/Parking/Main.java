package tp.Examenes.SegundoParcial.Parking;

public class Main {
    
    private static final int N_PLAZAS = 1;
    private static final int N_AUTOS = 2;
    private static final int N_VECES = 2;

    public static void main(String[] args) throws InterruptedException {
        Parking parking = new Parking(N_PLAZAS);
        Auto[] autos = new Auto[N_AUTOS];

        for (int i = 0; i < autos.length; i++) {
            autos[i] = new Auto(i + 1, parking, N_VECES);
        }

        for (Auto auto : autos) {
            auto.start();
        }

        for (Auto auto : autos) {
            auto.join();
        }

        log("Total de entradas: " + parking.getTotalEntradas());
    }

    private static final java.util.Random random = new java.util.Random();

    static void log(String mensaje) {
        System.out.println(Thread.currentThread().getName() + ": " + mensaje);
    }

    static int tiempoEstacionado() {
        return random.nextInt(1200);
    }
}
