package tp.Examenes.PrimerParcial.AplicaciónDeTareas;

public abstract class GenericTask {

    private String name;
    private boolean complete;
    private int id;

    public GenericTask(String name) {
        this.name = name;
        this.complete = false;
        this.id = TaskUtils.getUniqueId();
    }

    public int getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public void setCompleted(boolean newState) {
        this.complete = newState;
    }

    @Override
    public String toString() {
        return id + "," + name + ", " + complete;
    }

    public abstract  void printStatus();
}