package tp.Examenes.SegundoParcial.ComputingService;

/**
* Clase ya implementada. No es necesario modificarla.
*
* Agrupa los datos tiempo de CPU y cantidad de Memoria.
*
*/
public class Resources {

    private final long cpu;
    private final int mem;

    public Resources(long cpu, int mem) {
        this.cpu = cpu;
        this.mem = mem;
    }

    public long getCpu() {
        return cpu;
    }

    public int getMem() {
        return mem;
    }
}
