package tp.Examenes.PrimerParcial.AsistenteDeTienda;

/*Creamos la clase abstracta "Persona" */
public abstract class Persona {

    /*Iniciamos las variables para crearlas en el constructor */
    private String empleado;
    private String id;
    
    public Persona(String empleado, String id) {
        this.empleado = empleado;
        this.id = id;
    }

    /*Creamos el metodo "getId()" que devueve el identificador del empleado */
    public String getId() {
        return this.id;
    }

    /*Creamos el metodo "getName()" que devuelve el nombre del empleado */
    public String getName() {
        return this.empleado;
    }

    /*Creamos el metodoo abstracto "EstadoActual()" que imprimir un mensaje. No retorna nada */
    public abstract void EstadoActual();
}
