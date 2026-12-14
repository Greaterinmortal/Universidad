package tp.practicas;

import java.util.List;
import java.util.NavigableMap;
import java.util.TreeMap;

/** Catálogo del modelo auxiliar para el ensayo local. */
public final class OfferedCourses {
    private final NavigableMap<Integer, Course> courses = new TreeMap<>();

    public boolean addCourse(Course course) {
        return courses.putIfAbsent(course.getCode(), course) == null;
    }

    public List<Course> getCourses() {
        return List.copyOf(courses.values());
    }
}
