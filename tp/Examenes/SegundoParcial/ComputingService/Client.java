package tp.Examenes.SegundoParcial.ComputingService;

public class Client extends Thread {
    
    private int id;
    private Resources resource;
    private int repeticiones;
    private ComputingService servicio;

    public Client(int id, Resources res, int reps, ComputingService servicio) {
        this.id = id;
        this.resource = res;
        this.repeticiones = reps;
        this.servicio = servicio;
        setName("Client-" + this.id);
    }

    @Override
    public void run() {
        for (int i = 0; i < repeticiones; i++) {
            try {
                if (!servicio.request(resource)) {
                    Simulador.log(getName() + ": Recursos fuera de rango", resource);
                    return;
                }
            } catch (InterruptedException e) {
                return;
            }
            Simulador.log(getName() + ": Recursos reservados", resource);

            try {
                Thread.sleep(resource.getCpu());
            } catch (InterruptedException e) {
                return;
            } finally {
                servicio.release(resource);
                Simulador.log(getName() + ": Recursos liberados", resource);
            }
            Thread.yield();
        }
    }
}
