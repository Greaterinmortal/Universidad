package tp.practicas;

import javax.swing.*;
import java.awt.*;
import java.util.*;

public class EnrollStudentDialog extends JDialog {
    
    // Grupo de asignaturas del tipo JComboBox
    private JComboBox<Course> coursesCombo;
    
    //  Boolenano que indica si se ha seleccionado una asignatura
    private boolean accepted = false;

    public EnrollStudentDialog(JFrame owner, Student student, Collection<Course> availableCourses) {
        super(owner, true);
        setTitle("Matricular Estudiante");
        JPanel pane = (JPanel) getContentPane();
        pane.setLayout(new BoxLayout(pane, BoxLayout.Y_AXIS));
        JTextField name = new JTextField(15);
        name.setText(student.getName());
        name.setEditable(false);
        pane.add(name);
        
        coursesCombo = new JComboBox<>();
        for (Course course : availableCourses) {
            coursesCombo.addItem(course);
        }
        coursesCombo.setSelectedIndex(-1);
        pane.add(coursesCombo);
        
        JButton aceptar = new JButton("Aceptar");
        JButton cancelar = new JButton("Cancelar");
        
        cancelar.addActionListener(event -> dispose());
        
        aceptar.addActionListener(event -> {
            if (getCourse() == null) {
                JOptionPane.showMessageDialog(this, "Selecciona una asignatura");
            } else {
                accepted = true;
                dispose();
            }
        });
        
        JPanel botones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        botones.add(cancelar);
        botones.add(aceptar);
        pane.add(botones);
        
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        pack();
        setSize(Math.max(getWidth(), 320), getHeight());
        setLocationRelativeTo(owner);
        setVisible(true);
    }

    public boolean isAccepted() {
        return accepted;
    }


    public Course getCourse() {
        return (Course) coursesCombo.getSelectedItem();
    }
}
