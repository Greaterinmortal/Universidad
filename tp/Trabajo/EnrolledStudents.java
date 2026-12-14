package tp.practicas;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.NavigableMap;
import java.util.TreeMap;

/** Registro de estudiantes del modelo auxiliar para el ensayo local. */
public final class EnrolledStudents {
    private final NavigableMap<Integer, Student> students = new TreeMap<>();

    public boolean addStudent(Student student) {
        return students.putIfAbsent(student.getId(), student) == null;
    }

    public boolean removeStudent(int id) {
        return students.remove(id) != null;
    }

    public Student getStudent(int id) {
        return students.get(id);
    }

    public Collection<Student> getAllStudents() {
        return List.copyOf(students.values());
    }

    public Collection<Student> getStudentsByErasmus(boolean erasmus) {
        List<Student> matches = new ArrayList<>();
        for (Student student : students.values()) {
            if (student.isErasmus() == erasmus) {
                matches.add(student);
            }
        }
        return matches;
    }
}
