package tp.Examenes.PrimerParcial.AplicaciónDeTareas;

public class SimpleTask extends GenericTask {

        public SimpleTask(String name) {
            super(name);
        }

        @Override 
        public void printStatus() {
            String text = toString();
            String newText = text + ", Simple";
            System.out.println(newText);
        }
}