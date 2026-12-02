package tp.Examenes.SegundoParcial.Golf;

public class Club {

    private int pelotasDisponibles;
    private int palosDisponibles;

    public Club(int pelotas, int palos) {
        this.pelotasDisponibles = pelotas;
        this.palosDisponibles = palos;
    }

    public synchronized void reservar(int pelotas, int palos) throws InterruptedException {
        while (this.pelotasDisponibles < pelotas || this.palosDisponibles < palos) {
            wait();
        }
        this.pelotasDisponibles -= pelotas;
        this.palosDisponibles -= palos;
        Simulador.log("Quedan " + this.pelotasDisponibles + " pelotas y " + this.palosDisponibles + " palos");
    }

    public synchronized void devolver(int pelotas, int palos) {
        this.pelotasDisponibles += pelotas;
        this.palosDisponibles += palos;
        notifyAll();
        Simulador.log("Quedan " + this.pelotasDisponibles + " pelotas y " + this.palosDisponibles + " palos");
    }
}
