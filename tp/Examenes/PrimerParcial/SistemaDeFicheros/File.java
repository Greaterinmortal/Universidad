package tp.Examenes.PrimerParcial.SistemaDeFicheros;

public class File extends Node {

    public File(String name, String owner) {
        super(name, owner);
    }

    @Override
    public String toString() {
        String text = "file:";
        return text + super.toString();
    }

    @Override
    public int getSize() {
        //return Tools.nodeSize(this);
        return 1;
    }
}