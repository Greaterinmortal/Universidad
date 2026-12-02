package tp.Examenes.PrimerParcial.MensajeriaElectronica;

public class Person extends Contact {

    private String telefono;

    public Person(String persona, String telefono) {
        super(persona);
        this.telefono = telefono;
    }

    public String toString() {
        return getName() + ": " + this.telefono;
    }
    
    @Override
    public void sendSMS(String sms) {
        System.out.println(2);
        //System.out.println(SMSTools.sendMessage(this.telefono));
    }
}
