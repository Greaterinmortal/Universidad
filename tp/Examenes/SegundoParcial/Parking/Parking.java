package tp.Examenes.SegundoParcial.Parking;

public class Parking {
    
    private int plazasLibres;
    private int totalEntradas;

    public Parking(int capacidad) {
        this.plazasLibres = capacidad;
        this.totalEntradas = 0;
    }

    public synchronized void entrar() throws InterruptedException {
        while (plazasLibres == 0) {
            wait();
        }
        this.plazasLibres--;
        this.totalEntradas++;

    }

    public synchronized void salir() {
        plazasLibres++;
        notifyAll();
    }

    public int getTotalEntradas() {
        return this.totalEntradas;
    }
}
