package tp.Examenes.PrimerParcial.SistemaDeFicheros;

import java.util.Collection;
import java.util.ArrayList;
import java.util.List;

public class Directory extends Node {

    private List<Node> nodos = new ArrayList<>();

    public Directory(String name, String owner) {
        super(name, owner);
    }

    public boolean addNode(Node nuevo) {
        if (nuevo == null || nuevo.getName().equals(".") || nuevo.getName().equals("..")) {
            return false;
        } else {
            nodos.add(nuevo);
            return true;
        }
    }

    public boolean hasOwnerFiles(String usuario) {
        for (Node nodo : nodos) {
            if (nodo instanceof File) {
                if (nodo.getOwner().equals(usuario)) {
                    return true;
                }
            } else if (nodo instanceof Directory) {
                Directory subcarpeta = (Directory) nodo;
                if (subcarpeta.hasOwnerFiles(usuario)) {
                    return true;
                }
            }
        }
        return false;
    }

    public Collection<Node> getNodesByOwnerAndName() {
        List<Node> copia = new ArrayList<>(nodos);
        copia.sort((a, b) -> {
            int resultado = a.getOwner().compareTo(b.getOwner());
            if (resultado == 0) {
                return a.getName().compareTo(b.getName());
            }
            return resultado;
        });
        return copia;
    }

    public int getSize() {
        int total = 2;
        //int total = Tools.nodeSize(this);
        for (Node nodo : nodos) {
            total += nodo.getSize();
        }
        return total;
    }
}