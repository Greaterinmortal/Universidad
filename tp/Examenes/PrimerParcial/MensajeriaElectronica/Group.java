package tp.Examenes.MensajeriaElectronica;

import java.util.ArrayList;
import java.util.List;

public class Group extends Contact {

    List<Contact> contactos = new ArrayList<>();

    public Group(String grupo) {
        super(grupo);
    }

    public boolean isMember(int id) {
        for (Contact contacto : contactos) {
            if (contacto.getId() == id) {
                return true;
            } else if (contacto instanceof Group) {
                Group subgrupo = (Group) contacto;
                if (subgrupo.isMember(id)) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean add(Contact contacto) {
        if (this == contacto || isMember(contacto.getId())) {
            return false;
        }
        contactos.add(contacto);
        return true;
    }

    public boolean remove();
    
}
