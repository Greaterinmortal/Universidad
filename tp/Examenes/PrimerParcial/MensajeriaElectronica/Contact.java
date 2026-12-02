package tp.Examenes.PrimerParcial.MensajeriaElectronica;

public abstract class Contact {
    
    private String contacto;
    private int id;

    public Contact(String contacto) {
        this.contacto = contacto;
        this.id = 2;
        //this.id = SMSTools.getUniqueId();
    }

    public int getId() {
        return this.id;
    }

    public String getName() {
        return this.contacto;
    }

    public abstract void sendSMS(String sms);
}
