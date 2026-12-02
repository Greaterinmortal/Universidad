package tp.Examenes.PrimerParcial.AsistenteDeTienda;

/**
* Clase SoftwareMain que representa la
* aplicación principal del software.
*/
public class SoftwareMain {
/**
* Método main
*/
    public static void main(String[] args){
        // DESCOMENTAR cuando estén desarrolladas las clases
        Cliente c1 = new Cliente("Nacho","5555380", "cafetera");
        Cliente c2 = new Cliente("Carlos","55541501", "pantalla");
        Cliente c3 = new Cliente("Marcos","5556380", "ipads");
        Cliente c4 = new Cliente("Ana","5557780", "ordenador");
        Cliente c5 = new Cliente("Cecilia","5557781", "pantalla");

        Vendedor v1 = new Vendedor("Mario","7557781");
        Vendedor v2 = new Vendedor("Michela","7757781");
        Vendedor v3 = new Vendedor("Armando","7759781");
        Vendedor v4 = new Vendedor("Carmen","7757788");

        v1.add(c1);
        v1.add(c2);
        v2.add(c3);
        v3.add(c1); // No debería poder si a c1 ya lo tiene asignado v1
        v4.add(c4);
        v4.add(c5);
        
        v1.EstadoActual();
        c1.EstadoActual();
        v1.remove(c1.getId());
        //Modifique el main para comprobar getClient()
    }
}
