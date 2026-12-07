package negocio;

import java.sql.SQLException;
import java.util.List;
import modelo.Curso;
import modelo.Estudiante;

//ProfesorNegocio permite al profesor consultar y administrar sus cursos
// Antes de modificar, eliminar o consultar estudiantes, verifica que ese curso le pertenezca
public class ProfesorNegocio {

    private final CursoNegocio cursoNegocio;
    private final InscripcionNegocio inscripcionNegocio; // Declara las clases de negocio que necesita para trabajar con cursos e inscripciones
    //y no se reemplazaran después de asignarlas

    public ProfesorNegocio() {
        cursoNegocio = new CursoNegocio();
        inscripcionNegocio = new InscripcionNegocio();
    } // El constructor crea los objetos que usará esta clase para realizar esas operaciones
    
    //Listar los cursos del profesor
    public List<Curso> listarMisCursos(int idProfesor)
            throws SQLException { // Recibe el ID del profesor y devuelve una lista de sus cursos
        validarIdProfesor(idProfesor);
        return cursoNegocio.listarCursosDelProfesor(idProfesor);
        // Primero comprueba que el ID sea válido, si lo es, pide a CursoNegocio los cursos de ese profesor
    }

        //Crea un curso
    public boolean crearCurso(Curso curso, int idProfesor)
            throws SQLException { // recibe los datos del curso y el id del profesor que lo crea
        validarIdProfesor(idProfesor);
        // El profesor activo queda asignado como dueño del curso.
        curso.setIdProfesor(idProfesor);

        return cursoNegocio.crearCurso(curso);
        //Valida el id del profesor, lo asigna al curso y luego pide a CursoNegocio que valide y cree el curso
    }

    //Actualizar un curso
    public boolean actualizarCurso(Curso curso, int idProfesor)
            throws SQLException { //Recibe el curso con los datos actualizados y el id del profesor que intenta modificarlo
        validarIdProfesor(idProfesor); // comprueba que el id del profesor sea válido
        if (curso == null) {
        throw new IllegalArgumentException("El curso no puede estar vacío.");
    } // Comprueba que se haya recibido un objeto Curso. Si es null, lanza un error

        if (!profesorEsDuenoDelCurso(idProfesor, curso.getIdCurso())) {
            throw new IllegalArgumentException(
                    "No puedes modificar un curso que no te pertenece."
            );
        } // Comprueba que el curso pertenezca a ese profesor. ! significa “no”, si el profesor no es dueño, lanza un error

        curso.setIdProfesor(idProfesor);
        return cursoNegocio.actualizarCurso(curso);
    } //Asigna al curso el id del profesor y delega la actualización a CursoNegocio.

    //Eliminar un curso
    public boolean eliminarCurso(int idCurso, int idProfesor)
            throws SQLException { // Recibe el ID del curso que se quiere eliminar y el ID del profesor que solicita la operación
        validarIdProfesor(idProfesor);

        if (!profesorEsDuenoDelCurso(idProfesor, idCurso)) {
            throw new IllegalArgumentException(
                    "No puedes eliminar un curso que no te pertenece."
            );
        } //valida el ID del profesor. Después llama a profesorEsDuenoDelCurso 
            //Si el curso no le pertenece, lanza un error, si sí le pertenece, pide a CursoNegocio que lo elimine

        return cursoNegocio.eliminarCurso(idCurso);
    }
    
        //Listar los estudiantes de un curso
    public List<Estudiante> listarEstudiantesDelCurso(
            int idCurso, int idProfesor) throws SQLException { 
        //Recibe el id del curso y el id del profesor, devuelve la lista de estudiantes inscritos, si el curso pertenece a ese profesor.
        validarIdProfesor(idProfesor);

        if (!profesorEsDuenoDelCurso(idProfesor, idCurso)) {
            throw new IllegalArgumentException(
                    "No puedes consultar un curso que no te pertenece."
            );
        }

        return inscripcionNegocio.listarEstudiantesDelCurso(idCurso);
    } //primero valida al profesor y comprueba que sea dueño del curso, si la comprobación pasa, delega la consulta a InscripcionNegocio

    //Comprobar el dueño del curso
    private boolean profesorEsDuenoDelCurso(
            int idProfesor, int idCurso) throws SQLException { 
        //es un método privado que comprueba si un curso pertenece al profesor indicado 
        //devuelve true si encuentra el curso entre los cursos de ese profesor y false si no lo encuentra

        List<Curso> cursos = cursoNegocio.listarCursosDelProfesor(idProfesor); // Obtiene la lista de cursos del profesor

        for (Curso curso : cursos) { //recorre la lista curso por curso
            if (curso.getIdCurso() == idCurso) {
                return true; //compara el ID de cada curso con el ID buscado. Si coinciden, devuelve true.
            }
        }

        return false; //si termina de recorrer la lista y no encuentra el curso, devuelve false
    }
    //Validar el id del profesor
    private void validarIdProfesor(int idProfesor) {
        if (idProfesor <= 0) {
            throw new IllegalArgumentException(
                    "El profesor no es válido."
            ); // Comprueba que el ID del profesor sea positivo, si es cero o negativo, lanza un error
        }
    }
}
