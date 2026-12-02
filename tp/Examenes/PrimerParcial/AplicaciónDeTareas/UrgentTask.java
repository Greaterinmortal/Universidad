package tp.Examenes.PrimerParcial.AplicaciónDeTareas;

public class UrgentTask extends GenericTask {

    private int period;

    public UrgentTask(String name, int period) {
        super(name);
        this.period = period;
    }

    public int getFrequency() {
        return this.period;
    }

    public void printStatus() {
        String text = toString();
        String newText = text + ", Urgente, " + period;

        System.out.println(newText);
    }
}