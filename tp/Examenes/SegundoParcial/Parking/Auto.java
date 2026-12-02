package tp.Examenes.SegundoParcial.Parking;

public class Auto extends Thread {
    
    private int id;
    private Parking parking;
    private int repeticiones;

    public Auto(int id, Parking parking, int repeticiones) {
        this.id = id;
        this.parking = parking;
        this.repeticiones = repeticiones;
        setName("Auto" + "-" + this.id);
    }

    @Override 
    public void run() {
        for (int i = 0; i < this.repeticiones; i++) {
            Main.log("Solicitando acceso");
            try {
                parking.entrar();
            } catch (InterruptedException e) {
                return;
            }

            try {
                Main.log("Estacionado");
                Thread.sleep(Main.tiempoEstacionado());
            } catch (InterruptedException e) {
                return;
            } finally {
                Main.log("Saliendo");
                parking.salir();
            }
            Thread.yield();
        }
    }
}
