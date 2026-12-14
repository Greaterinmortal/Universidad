package tp.practicas;

import java.util.Objects;

/** Asignatura del modelo auxiliar para el ensayo local. */
public final class Course {
    private final int code;
    private final String name;

    public Course(int code, String name) {
        this.code = code;
        this.name = Objects.requireNonNull(name);
    }

    public int getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    @Override
    public boolean equals(Object other) {
        return other instanceof Course && code == ((Course) other).code;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(code);
    }

    @Override
    public String toString() {
        return code + " - " + name;
    }
}
