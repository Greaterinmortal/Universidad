package tp.Examenes.PrimerParcial.AsistenteDeTienda;

import java.util.ArrayList;
import java.util.List;

public class Vendedor extends Persona{
    
    private List<Persona> personas = new ArrayList<>();

    public Vendedor(String empleado, String id) {
        super(empleado, id);
    }

    public boolean isMember(Persona nuevo) {
        if (nuevo == null || !personas.contains(nuevo)) {
            return false;
        } else {
            return true;
        }
    }

    public boolean add(Persona nuevo) {
        if (this == nuevo || personas.contains(nuevo)) {
            return false;
        } else {
            if (nuevo instanceof Cliente) {
                Cliente cliente = (Cliente) nuevo;

                if (cliente.getVendedor() != null ) {
                    return false;
                } else {
                    personas.add(cliente);
                    cliente.setVendedor(this);
                    return true;
                }
            }
            return false;
        }
    }

    public boolean remove(String id) {
        for (Persona persona : personas) {
            if (!persona.getId().contains(id)) {
                return false;
            } else {
                personas.remove(persona);
                return true;
            }
        }
        return false;   
    }

    public List<Persona> getClient() {
        List<Persona> copia = new ArrayList<>(personas);
        copia.sort((a, b) -> {
            int resultado = a.getName().compareTo(b.getName());
            if (resultado == 0) {
                return a.getId().compareTo(b.getId());
            } else {
                return resultado;
            }
        });
        return copia;
    }

    public void EstadoActual() {
        personas.sort((a, b) -> a.getId().compareTo(b.getId()));
        System.out.println(personas);
    }
}
