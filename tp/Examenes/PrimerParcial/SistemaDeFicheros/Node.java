package tp.Examenes.PrimerParcial.SistemaDeFicheros;

public abstract class Node {

    private static int nextNodeId = 1;

    private String name;
    private String owner;
    private int id;

    public Node(String name, String owner) {
        this.name = name;
        this.owner = owner;
        this.id = createNodeId();
    }

    private static synchronized int createNodeId() {
        return nextNodeId++;
    }

    public int getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public String getOwner() {
        return this.owner;
    }

    public String toString() {
        return "[" + this.owner + "]" + " - " + this.name;
    }

    public abstract int getSize();
}