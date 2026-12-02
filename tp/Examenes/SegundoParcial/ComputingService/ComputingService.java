package tp.Examenes.SegundoParcial.ComputingService;

public class ComputingService {

    private long maxCpu;
    private int maxMem;

    private long cpuDisponible;
    private int memDisponible;

    private long cpuConsumida;
    private int memConsumida;
    
    public ComputingService(long maxCpu, int maxMem) {
        this.maxCpu = maxCpu;
        this.maxMem = maxMem;
        this.cpuDisponible = maxCpu;
        this.memDisponible = maxMem;
        this.cpuConsumida = 0;
        this.memConsumida = 0;
    }

    public synchronized boolean request(Resources res) throws InterruptedException {
        if (res.getCpu() > maxCpu || res.getMem() > maxMem) {
            return false;
        } else {
            while (res.getCpu() > cpuDisponible || res.getMem() > memDisponible) {
                wait();
            }
            cpuDisponible -= res.getCpu();
            memDisponible -= res.getMem();
            return true;
        }
    }

    public synchronized void release(Resources res) {
        cpuConsumida += res.getCpu();
        memConsumida += res.getMem();

        cpuDisponible += res.getCpu();
        memDisponible += res.getMem();

        notifyAll();
    }

    public Resources getServedResources() {
        return new Resources(cpuConsumida, memConsumida);
    }
}
