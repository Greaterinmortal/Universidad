package tp.practicas;

import java.util.Collection;
import java.util.List;
import java.util.NavigableMap;
import java.util.Objects;
import java.util.TreeMap;

/** Estudiante del modelo auxiliar para el ensayo local. */
public final class Student {
    private final int id;
    private String name;
    private boolean erasmus;
    private final NavigableMap<Integer, Course> courses = new TreeMap<>();

    public Student(int id, String name, boolean erasmus) {
        this.id = id;
        this.name = Objects.requireNonNull(name);
        this.erasmus = erasmus;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = Objects.requireNonNull(name);
    }

    public boolean isErasmus() {
        return erasmus;
    }

    public void setErasmus(boolean erasmus) {
        this.erasmus = erasmus;
    }

    public boolean enrollCourse(Course course) {
        return courses.putIfAbsent(course.getCode(), course) == null;
    }

    public Collection<Course> getEnrolledCourses() {
        return List.copyOf(courses.values());
    }

    @Override
    public String toString() {
        return id + " - " + name;
    }
}
