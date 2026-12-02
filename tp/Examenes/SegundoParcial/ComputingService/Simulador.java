package tp.Examenes.SegundoParcial.ComputingService;

import java.util.concurrent.ThreadLocalRandom;
/**
* Contiene el método "main" y funciones de utilidades.
*
* La función "createResources()" se puede usar para instanciar objetos de tipo
* "Resources" con valores aleatorios.
*
*/
public class Simulador {

    private static long tini = System.currentTimeMillis();

    private static final int N_CLIENTS = 10;
    private static final int N_ITERATIONS = 2;

    private static final long MAX_CPU = 6000;
    private static final int MAX_MEM = 100;

    public static void main(String[] args) throws InterruptedException {
        // Crear instancia de Servicio de Computación
        // Crear 10 clientes
        // Opcional: iniciar thread de tipo daemon
        // Iniciar la ejecución de los 10 clientes
        // Esperar a la finalización de los 10 clientes
        // Mostrar la cantidad total de CPU y memoria consumida
        ComputingService servidor = new ComputingService(MAX_CPU, MAX_MEM);
        Client[] clientes = new Client[N_CLIENTS];

        for (int i = 0; i < clientes.length; i++) {
            clientes[i] = new Client(i + 1, createResources(), N_ITERATIONS, servidor);
        }

        for (Client cliente : clientes) {
            cliente.start();
        }

        for (Client cliente : clientes) {
            cliente.join();
        }

        log("Recursos totales", servidor.getServedResources());

    }

    /**
    * Crea un objeto de tipo Resources con valores aleatorios.
    */
    private static Resources createResources() {
        final int MAX_CPU_SECS_PER_TASK = 3;
        final int MAX_MEM_PER_TASK = 30;
        return new Resources(
            (ThreadLocalRandom.current().nextLong(MAX_CPU_SECS_PER_TASK) + 1) * 1000,
            ThreadLocalRandom.current().nextInt(MAX_MEM_PER_TASK) + 1);
    }

    /**
    * Imprime un cadena con la forma "CPU total: [valor] , Mem total: [valor]"
    *
    */
    public static void log(String cadena, Resources res) {
        long cur=System.currentTimeMillis();
        String message = String.format("%s (CPU: %d, Mem: %d)", cadena, res.getCpu(), res.getMem());
        String t= String.format("%6.1fs \033[1;33m%s\033[m\n", (cur-tini)/1000.0, message);
        synchronized(System.out) {
            System.out.print(t);
        }
    }
}