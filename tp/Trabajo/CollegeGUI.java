package tp.practicas;

import javax.swing.*;
import java.awt.*;
import java.util.*;


public class CollegeGUI extends JFrame {

    // Datos del centro educativo
    private static final OfferedCourses offeredCourses = new OfferedCourses();
    private static final EnrolledStudents enrolledStudents = new EnrolledStudents();


    // Area de texto para mostrar las asignaturas
    private JTextArea coursesTextArea;
    // Lista para mostrar los estudiantes
    private JList<Student> studentsList;
    // Modelo con los datos del JList de estudiantes
    private final DefaultListModel<Student> listModel = new DefaultListModel<>();
    
    // Campo de texto para el id del estudiante
    private JTextField idField;
    // Campo de texto para el nombre del estudiante
    private JTextField nameField;
    // Checkbox
    private JCheckBox checkBox;
    // Área de listas de asignaturas
    private JScrollPane scrollAsig;
    // Área de texto de las asignaturas
    private JTextArea areaAsig;
    
    // Botón de radio Todos
    private JRadioButton todos;
    // Botón de radio Erasmus
    private JRadioButton erasmus;
    //Botón de radio No Erasmus
    private JRadioButton noErasmus;
    // Botón de radio Código
    private JRadioButton code;
    // Botón de radio Nombre
    private JRadioButton name;
    
    // Botón de añadir
    private JButton añadir;
    // Botón de modificar
    private JButton modificar;
    //Botón de borrar
    private JButton borrar;
    // Botón de matricular
    private JButton matricular;
    
    // Botón de Menú Modificar
    private JMenuItem modStudentMenuItem;
    // Botón de Menú Borrar
    private JMenuItem delStudentMenuItem;
    // Botón de Menú Matricular
    private JMenuItem enrollStudentMenuItem;
    

    /**
     * Constructor que crea la ventana principal de la aplicación.
     */
    public CollegeGUI() {
        super("Gestión del Centro Educativo");
        super.setSize(700, 400);

        InitialData.init(offeredCourses);

        JPanel contentPane = new JPanel();
        contentPane.setLayout(new BorderLayout());

        createMenu();
        contentPane.add(createBody(), BorderLayout.CENTER);

        // Reemplaza el panel de contenido por defecto por el personalizado
        setContentPane(contentPane);

        // Boilerplate code to set up the JFrame
        super.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        super.pack();
        super.setLocationRelativeTo(null); // Center the window
        super.setVisible(true);
    }

    /**
     * Crea la barra de menú con las opciones de la aplicación.
     */
    private void createMenu() {
        JMenuBar menuBar = new JMenuBar();
        super.setJMenuBar(menuBar);
        
        // Menú "Acciones"
        JMenu actionsMenu = new JMenu("Acciones");
            
            // Añadir
        JMenuItem addStudentMenuItem = new JMenuItem("Añadir estudiante");
        actionsMenu.add(addStudentMenuItem);
        addStudentMenuItem.addActionListener(event -> añadir.doClick());
            
            // Modificar
        modStudentMenuItem = new JMenuItem("Modificar estudiante");
        modStudentMenuItem.setEnabled(false);
        actionsMenu.add(modStudentMenuItem);
        modStudentMenuItem.addActionListener(event -> modificar.doClick());
            
            // Borrar
        delStudentMenuItem = new JMenuItem("Borrar estudiante");
        delStudentMenuItem.setEnabled(false);
        actionsMenu.add(delStudentMenuItem);
        delStudentMenuItem.addActionListener(event -> borrar.doClick());
            
            // Matricular
        enrollStudentMenuItem = new JMenuItem("Matricular estudiante");
        enrollStudentMenuItem.setEnabled(false);
        actionsMenu.add(enrollStudentMenuItem);
        enrollStudentMenuItem.addActionListener(event -> matricular.doClick());
            
            // Salir
        JMenuItem salir = new JMenuItem("Salir");
        actionsMenu.addSeparator();
        actionsMenu.add(salir);
        salir.addActionListener(event -> System.exit(0));
        
        menuBar.add(actionsMenu);
        
        // Menú "Ayuda"
        JMenu helpMenu = new JMenu("Ayuda");
        
        JMenuItem acercaDe = new JMenuItem("Acerca de...");
        helpMenu.add(acercaDe);
        acercaDe.addActionListener(event -> {
            JOptionPane.showMessageDialog(
                this, 
                "Práctica de Tecnologías de Programación\nGrupo 47-2\nFecha de Entrega: 13/12/2026", 
                "Acerca de...",
                JOptionPane.INFORMATION_MESSAGE);
        });
        
        menuBar.add(helpMenu);
    }

    private JTabbedPane createBody() {
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.addTab("Estudiantes", createStudentControls());
        tabbedPane.addTab("Asignaturas", createCourseControls());
        return tabbedPane;
    }

    /*
     * Crea el panel de estudiantes con la lista de estudiantes a la izquierda; y el panel de
     * información del estudiante seleccionado a la derecha.
     */
    private JPanel createStudentControls() {
        JPanel fullPane = new JPanel();
        fullPane.setLayout(new BoxLayout(fullPane, BoxLayout.Y_AXIS));

        JPanel bodyPane = new JPanel();
        bodyPane.setLayout(new BoxLayout(bodyPane, BoxLayout.X_AXIS));
        bodyPane.add(createStudentsListPanel());
        bodyPane.add(Box.createHorizontalStrut(10));
        bodyPane.add(createStudentsInfoPanel());

        fullPane.add(bodyPane);
        
        studentsList.addListSelectionListener(event -> {
            Student selectedStudent = studentsList.getSelectedValue();
            boolean seleccion = selectedStudent != null;
            
            modificar.setEnabled(seleccion);
            borrar.setEnabled(seleccion);
            matricular.setEnabled(seleccion);
            
            actualizarDetalle(selectedStudent);
            
            modStudentMenuItem.setEnabled(seleccion);
            delStudentMenuItem.setEnabled(seleccion);
            enrollStudentMenuItem.setEnabled(seleccion);
            
            
        });
        
        return fullPane;
    }
    
    private void actualizarDetalle(Student selectedStudent) {
        if (selectedStudent == null) {
            idField.setText("");
            nameField.setText("");
            checkBox.setSelected(false);
            areaAsig.setText("");
            return;
        } else {
            String id = String.valueOf(selectedStudent.getId());
            idField.setText(id);
            nameField.setText(selectedStudent.getName());
            StringBuilder textAsig = new StringBuilder();
            for (Course course : selectedStudent.getEnrolledCourses()) {
                textAsig.append(course.toString());
                textAsig.append("\n");
            }
            areaAsig.setText(textAsig.toString());
            checkBox.setSelected(selectedStudent.isErasmus());
        }
    }
    
    private void actualizarCatalogo(boolean porNombre) {
        ArrayList<Course> courses = new ArrayList<>(offeredCourses.getCourses());

        StringBuilder texto = new StringBuilder();
        
        if (porNombre == true) {
                courses.sort(Comparator.comparing(course -> course.getName()));
        } else {
            courses.sort(Comparator.comparing(course -> course.getCode()));
        }
        
        for (Course course : courses) {
            texto.append(course);
            texto.append("\n");
        }
        coursesTextArea.setText(texto.toString());
    }

    /*
     * Crea el panel con los controles que muestran la información del estudiante
     * seleccionado.
     */
    private JPanel createStudentsInfoPanel() {
        JPanel pane = new JPanel();
        pane.setLayout(new BoxLayout(pane, BoxLayout.Y_AXIS));
        pane.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createEmptyBorder(10, 10, 10, 10),
                        BorderFactory.createTitledBorder("Detalle")
                )
        );
        pane.add(new JLabel("ID: "));
        
        // Campo ID
        idField = new JTextField(8);
        idField.setMaximumSize(new Dimension(Integer.MAX_VALUE, idField.getPreferredSize().height));
        idField.setEditable(false);
        pane.add(idField);
        
        // Campo Nombre
        pane.add(new JLabel("Nombre: "));
        nameField = new JTextField(15);
        nameField.setMaximumSize(new Dimension(Integer.MAX_VALUE, nameField.getPreferredSize().height));
        nameField.setEditable(false);
        pane.add(nameField);
        
        // Checkbox Erasmus
        pane.add(new JLabel("Erasmus: "));
        checkBox = new JCheckBox();
        checkBox.setEnabled(false);
        pane.add(checkBox);
        
        // Campo de listado de asignaturas
        pane.add(new JLabel("Asignaturas: "));
        areaAsig = new JTextArea(5, 15);
        areaAsig.setEditable(false);
        scrollAsig = new JScrollPane(areaAsig);
        pane.add(scrollAsig);
        
        
        for (Component component : pane.getComponents()) {
            ((JComponent) component).setAlignmentX(Component.LEFT_ALIGNMENT);
        }
        return pane;
    }
    
    // Método que crea el id de los estudiantes
    private int nextStudentId() {
        int id = 1;
        while (enrolledStudents.getStudent(id) != null) {
            id++;
        }
        return id;
    }
    
    // Método que actualiza la lista visible según el filtro
    private void actualizarListaEstudiantes() {
        Collection<Student> visibles;
        
        if (erasmus.isSelected()) {
            visibles = enrolledStudents.getStudentsByErasmus(true);
        } else if (noErasmus.isSelected()) {
            visibles = enrolledStudents.getStudentsByErasmus(false);
        } else {
            visibles = enrolledStudents.getAllStudents();
        }
        
        listModel.clear();
        
        for (Student alumno : visibles) {
            listModel.addElement(alumno);
        }
    }

    /*
     * Panel con el listado de estudiantes y los controles para el filtrar el
     * contenido del mismo.
     */
    private JPanel createStudentsListPanel() {
        JPanel pane = new JPanel();
        pane.setLayout(new BoxLayout(pane, BoxLayout.Y_AXIS));
        pane.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createEmptyBorder(10, 10, 10, 10),
                        BorderFactory.createTitledBorder("Estudiantes")
                )
        );
        
        // Listado de estudiantes
        this.studentsList = new JList<>(listModel);
        studentsList.setPreferredSize(new Dimension(450, 320));
        studentsList.setMaximumSize(new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE));
        studentsList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        studentsList.setLayoutOrientation(JList.VERTICAL);
        JScrollPane scrollList = new JScrollPane(
                this.studentsList,
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollList.setMaximumSize(new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE));
        pane.add(scrollList);
        
        pane.add(Box.createVerticalStrut(10));
        pane.add(new JLabel("Filtrar por: "));
        
        // Grupo de botones de filtro
        ButtonGroup group = new ButtonGroup();
        todos = new JRadioButton("Todos");
        erasmus = new JRadioButton("Erasmus");
        noErasmus = new JRadioButton("No Erasmus");
        
        group.add(todos);
        group.add(erasmus);
        group.add(noErasmus);
        
        JPanel filtros = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        filtros.setAlignmentX(Component.LEFT_ALIGNMENT);
        filtros.add(todos);
        filtros.add(erasmus);
        filtros.add(noErasmus);
        
        pane.add(filtros);
        
        todos.setSelected(true);
        
        todos.addActionListener(event -> actualizarListaEstudiantes());
        erasmus.addActionListener(event -> actualizarListaEstudiantes());
        noErasmus.addActionListener(event -> actualizarListaEstudiantes());
        
        // Añadir
        añadir = new JButton("Añadir");
        
        añadir.addActionListener(event -> {
            AddStudentDialog dialog = new AddStudentDialog(this, null, nextStudentId());
            if (dialog.isAccepted()) {
                Student student = new Student(dialog.getStudentId(), dialog.getStudentName(), dialog.isErasmus());
                
                if (enrolledStudents.addStudent(student)) {
                    actualizarListaEstudiantes();
                }
            }
        });
        
        // Modificar
        modificar = new JButton("Modificar");
        modificar.setEnabled(false);
        
        modificar.addActionListener(event -> {
            Student student = studentsList.getSelectedValue();
            if (student == null) {
                return;
            }
            
            AddStudentDialog dialog = new AddStudentDialog(this, student, student.getId());
            if (dialog.isAccepted()) {
                student.setName(dialog.getStudentName());
                student.setErasmus(dialog.isErasmus());
                
                actualizarListaEstudiantes();
                studentsList.setSelectedValue(student, true);
            }
        });
        
        // Borrar
        borrar = new JButton("Borrar");
        borrar.setEnabled(false);
        
        borrar.addActionListener(event -> {
            Student student = studentsList.getSelectedValue();
            if (student == null) {
                return;
            }
            
            int respuesta = JOptionPane.showConfirmDialog(this, "¿Quieres borrar a este alumno?",
                            "Borrar estudiante", JOptionPane.YES_NO_OPTION);
            if (respuesta == JOptionPane.YES_OPTION) {
                enrolledStudents.removeStudent(student.getId());
                listModel.removeElement(student);
            }
            
        });
        
        // Matricular
        matricular = new JButton("Matricular");
        matricular.setEnabled(false);
        
        matricular.addActionListener(event ->  {
            
            Student student = studentsList.getSelectedValue();
            if (student == null) {
                return;
            }
            
            Collection<Course> available = new ArrayList<>(offeredCourses.getCourses());
            available.removeAll(student.getEnrolledCourses());
            EnrollStudentDialog dialog = new EnrollStudentDialog(this, student, available);
            if (dialog.isAccepted() && student.enrollCourse(dialog.getCourse())) { 
                actualizarDetalle(student);
            }
        });
        
        // Panel de botones 
        JPanel acciones = new JPanel();
        acciones.setLayout(new BoxLayout(acciones, BoxLayout.X_AXIS));
        acciones.setAlignmentX(Component.LEFT_ALIGNMENT);
        acciones.add(añadir);
        acciones.add(Box.createHorizontalStrut(8));
        acciones.add(modificar);
        acciones.add(Box.createHorizontalStrut(8));
        acciones.add(borrar);
        acciones.add(Box.createHorizontalStrut(8));
        acciones.add(matricular);
        pane.add(acciones);
        
        return pane;
    }

    /*
     * Controles con las acciones relacionadas con asignaturas (segunda pestaña).
     * Listado con las asignaturas ofertadas con acciones para ordenarlas por código o
     * por nombre.
     */
    private JPanel createCourseControls() {
        JPanel pane = new JPanel();
        pane.setLayout(new BoxLayout(pane, BoxLayout.Y_AXIS));
        pane.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createEmptyBorder(10, 10, 10, 10),
                        BorderFactory.createTitledBorder("Asignaturas del Centro Educativo")
                )
        );
        
        // Área de texto con la lista de asignaturas
        this.coursesTextArea = new JTextArea(10, 25);
        this.coursesTextArea.setEditable(false);
        this.coursesTextArea.setMaximumSize(new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE));
        JScrollPane scrollPane = new JScrollPane(
                this.coursesTextArea,
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.setMaximumSize(new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE));
        pane.add(scrollPane);
        pane.add(Box.createVerticalStrut(10));
        
        // Filtro de Asignaturas
        ButtonGroup grupo = new ButtonGroup();
        code = new JRadioButton("Ordenar por ID");
        code.setSelected(true);
        code.addActionListener(event -> actualizarCatalogo(false));
        name = new JRadioButton("Ordenar por Nombre");
        name.addActionListener(event -> actualizarCatalogo(true));
        
        grupo.add(code);
        grupo.add(name);
        
        JPanel filtros = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        filtros.setAlignmentX(Component.LEFT_ALIGNMENT);
        filtros.add(code);
        filtros.add(name);
        
        pane.add(filtros);
        
        actualizarCatalogo(false);
        return pane;
    }

    /**
     * Método principal que lanza la aplicación.
     * @param args argumentos de entrada desde línea de comandos (no se usan)
     */
    public static void main(String[] args) {
        try {
            // setUIFont (new javax.swing.plaf.FontUIResource(Font.DIALOG,Font.PLAIN,16));
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (Exception ex) {
            System.err.println("No se pudo establecer el Look and Feel.");
        }

        SwingUtilities.invokeLater(() -> new CollegeGUI());
    }
}
