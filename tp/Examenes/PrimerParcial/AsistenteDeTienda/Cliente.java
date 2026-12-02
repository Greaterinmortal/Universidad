package tp.Examenes.PrimerParcial.AsistenteDeTienda;

public class Cliente extends Persona {
    
    private String objeto;
    private Vendedor vendedor;

    public Cliente(String cliente, String idCliente, String objeto) {
        super(cliente, idCliente);
        this.objeto = objeto;
    }

    public Vendedor getVendedor() {
        return this.vendedor;
    }

    public void setVendedor(Vendedor vendedor) {
        this.vendedor = vendedor;
    }

    public String toString() {
        return getName() + ": " + objeto;
    }

    @Override
    public void EstadoActual() {
        System.out.println("Atendido por " + vendedor.getName());
    }
}
