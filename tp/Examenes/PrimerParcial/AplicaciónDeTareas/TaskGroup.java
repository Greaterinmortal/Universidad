package tp.Examenes.PrimerParcial.AplicaciónDeTareas;

import java.util.ArrayList;
import java.util.List;
import java.util.Comparator;

public class TaskGroup extends GenericTask {

    private List<GenericTask> tasks = new ArrayList<>();

    public TaskGroup(String name) {
        super(name);
    }

    public boolean isMember(GenericTask other) {
        if (other == null || !tasks.contains(other)) {
            return false;
        } else {
            return true;
        } 
    }

    public boolean add(GenericTask other) {
        if (!(other instanceof SimpleTask || other instanceof UrgentTask) || tasks.contains(other)) {
            return false;
        } else {
            tasks.add(other);
            return true;
        }
    }
    
    public boolean remove(int id) {
        if (id < 0) {
            return false;
        } else {
            int i = 0;
            while (i < tasks.size()) {
                if (tasks.get(i).getId() == id) {
                    tasks.remove(i);
                    return true;
                }
                i++;
            }
            return false;
        }
    }

    private static class PorNombre implements Comparator<GenericTask> {
        @Override
        public int compare(GenericTask a, GenericTask b) {
            int resultado = a.getName().compareTo(b.getName());
            if (resultado == 0) {
                return Integer.compare(a.getId(), b.getId());
            } else {
                return resultado;
            }
        }
    }

    public List<GenericTask> getTasks() {
        List<GenericTask> copia = new ArrayList<>(tasks);
        copia.add(this);
        copia.sort(new PorNombre());
        return copia;
    }

    private static class PorId implements Comparator<GenericTask> {
        @Override
        public int compare(GenericTask a, GenericTask b) {
            return Integer.compare(a.getId(), b.getId());
        }
    }

    public void printStatus() {
        String encabezado = "Tareas del Grupo " + getName() + ":";
        System.out.println(encabezado);
        if (tasks.isEmpty()) {
            System.out.println("(sin tareas)");
        } else {
            List<GenericTask> copia = new ArrayList<>(tasks);
            copia.sort(new PorId());
            for (GenericTask tarea : copia) {
                tarea.printStatus();
            }
        }
    }
}