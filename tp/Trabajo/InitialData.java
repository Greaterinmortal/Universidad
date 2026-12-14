package tp.practicas;

import tp.practicas.Course;
import tp.practicas.OfferedCourses;


public class InitialData {

    /**
     * Constructor privado para evitar instanciación.
     */
    private InitialData() {
    }

    /**
     * Inicializa los datos de cursos ofrecidos.
     * 
     * @param offeredCourses la colección de cursos ofrecidos a inicializar.
     */
    static void init(OfferedCourses offeredCourses) {
        offeredCourses.addCourse( new Course(100, "Matemáticas") );
        offeredCourses.addCourse( new Course(101, "Lenguaje") );
        offeredCourses.addCourse( new Course(102, "Historia") );
        offeredCourses.addCourse( new Course(103, "Geografía") );
        offeredCourses.addCourse( new Course(104, "Física") );
        offeredCourses.addCourse( new Course(108, "Biología") );
        offeredCourses.addCourse( new Course(110, "Química") );
        offeredCourses.addCourse( new Course(111, "Ciencias Sociales") );
        offeredCourses.addCourse( new Course(112, "Ciencias de la Naturaleza") );
    }

}