package tp.practicas;

import javax.swing.*;
import java.awt.*;

public class AddStudentDialog extends JDialog {
    
    // Booleano que indica si el alumno es aceptado o no
    private boolean accepted = false;
    // ID estudiante
    private int studentId;
    // Campo de texto del nombre
    private JTextField nameField;
    // CheckBox erasmus
    private JCheckBox erasmusCheck;

    public AddStudentDialog(JFrame owner, Student student, int generatedId) {
        super(owner, true);
        if (student == null) {
            setTitle("Añadir estudiante");
            studentId = generatedId;
        } else {
            setTitle("Modificar estudiante");
            studentId = student.getId();
        }
        
        JPanel contentPane = (JPanel)getContentPane();
        contentPane.setLayout(new BoxLayout(contentPane, BoxLayout.Y_AXIS));
        
        // ID
        JTextField idField = new JTextField(8);
        idField.setText(String.valueOf(studentId));
        idField.setEditable(false);
        JPanel filaId = new JPanel(new FlowLayout(FlowLayout.LEFT));
        filaId.add(new JLabel("ID: "));
        filaId.add(idField);
        contentPane.add(filaId);
        
        // Nombre
        nameField = new JTextField(15);
        nameField.setEditable(true);
        JPanel filaNombre = new JPanel(new FlowLayout(FlowLayout.LEFT));
        filaNombre.add(new JLabel("Nombre: "));
        filaNombre.add(nameField);
        contentPane.add(filaNombre);
        
        // Erasmus
        erasmusCheck = new JCheckBox("Erasmus");
        erasmusCheck.setEnabled(true);
        contentPane.add(erasmusCheck);
        
        if (student != null) {
            nameField.setText(student.getName());
            erasmusCheck.setSelected(student.isErasmus());
        }
        
        // Aceptar y Cancelar
        JButton cancelar = new JButton("Cancelar");
        cancelar.addActionListener(event -> {
            dispose();
        });
        
        JButton aceptar = new JButton("Aceptar");
        aceptar.addActionListener(event -> {
            String name = nameField.getText().trim();
            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Introduce el nombre del estudiante.");
            } else if (!name.matches(".*\\p{L}.*") || name.matches(".*\\p{Nd}.*")) {
                JOptionPane.showMessageDialog(this, "El nombre no puede contener números y debe tener al menos una letra");
            } else {
                accepted = true;
                dispose();
            }
        });
        
        JPanel botones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        botones.add(cancelar);
        botones.add(aceptar);
        contentPane.add(new JSeparator());
        contentPane.add(botones);
        
        setResizable(false);
        setLocationRelativeTo(owner);

        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        pack();
        setVisible(true);
    }

    /**
     * Indica si el usuario ha pulsado el botón "Aceptar" para confirmar la creación del estudiante.
     *
     * @return true si se ha pulsado "Aceptar", false en caso contrario.
     */
    public boolean isAccepted() {
        return accepted;
    }

    /**
     * Retorna el identificador del estudiante creado.
     * Note que este método solo debe ser invocado si isAccepted() retorna true.
     *
     * @return Identificador del estudiante; o null si no se ha creado ningún estudiante.
     */
    public Integer getStudentId() {
        return studentId;
    }

    /**
     * Retorna el nombre del estudiante creado.
     * Note que este método solo debe ser invocado si isAccepted() retorna true.
     *
     * @return Nombre del estudiante; o null si no se ha creado ningún estudiante.
     */
    public String getStudentName() {
        return nameField.getText().trim();
    }

    /**
     * Indica si el estudiante creado es Erasmus o no.
     * Note que este método solo debe ser invocado si isAccepted() retorna true.
     *
     * @return true si el estudiante es Erasmus, false en caso contrario.
     */
    public boolean isErasmus() {
        return erasmusCheck.isSelected();
    }

}
