package negocio;

import java.sql.SQLException;
import java.util.List;
import modelo.Curso;

// EstudianteNegocio organiza las operaciones del estudiante: consultar cursos disponibles y propios, inscribirse y cancelar una inscripción
//Antes de hacer cambios, valida que los id sean correctos.
public class EstudianteNegocio {

    private final CursoNegocio cursoNegocio;
    private final InscripcionNegocio inscripcionNegocio; // Declara referencias a las clases de negocio que necesita
    //final indica que, una vez asignadas, esas referencias no se reemplazan

    public EstudianteNegocio() {
        cursoNegocio = new CursoNegocio();
        inscripcionNegocio = new InscripcionNegocio();
    } // Es el constructor, crea los objetos que esta clase usará para trabajar con cursos e inscripciones.

    //Listar cursos disponibles
    public List<Curso> listarCursosDisponibles() throws SQLException {
        return cursoNegocio.listarCursos(); // pide a CursoNegocio la lista de todos los cursos y la devuelve
    }
//Listar cursos del estudiante
    public List<Curso> listarMisCursos(int idEstudiante) // Recibe el id del estudiante y devuelve una lista de sus cursos
            throws SQLException {
        validarIdEstudiante(idEstudiante); // Comprueba que el ID sea válido antes de continuar
        return inscripcionNegocio.listarCursosDelEstudiante(idEstudiante);
    } // Pide a InscripcionNegocio los cursos en los que está inscrito ese estudiante y devuelve la lista
    
    //Inscribirse a un curso
    public boolean inscribirse(int idEstudiante, int idCurso)
            throws SQLException, InscripcionDuplicadaException { //Recibe los id del estudiante y del curso, devuelve si la inscripción se realizó
        //También puede indicar un error de base de datos o que la inscripción ya existía, mediante InscripcionDuplicadaException.
        validarIdEstudiante(idEstudiante); // verifica que el id del estudiante sea válido

        if (idCurso <= 0) {
            throw new IllegalArgumentException(
                    "Debes seleccionar un curso."
            );
        } // Comprueba que el id del curso sea mayor que cero. Si no lo es, lanza un error y detiene el método

        return inscripcionNegocio.inscribir(idEstudiante, idCurso); // Si los IDs pasan las validaciones, delega la inscripción a 
        //InscripcionNegocio y devuelve su resultado
    }

    //Cancelar inscripción
    public boolean cancelarInscripcion(int idEstudiante, int idCurso)
            throws SQLException { // recibe los id del estudiante y del curso cuya inscripción se quiere cancelar
        validarIdEstudiante(idEstudiante);

        if (idCurso <= 0) {
            throw new IllegalArgumentException(
                    "Debes seleccionar un curso."
            );
        }

        return inscripcionNegocio.cancelarInscripcion(
                idEstudiante, idCurso
        );
    } // Primero valida el ID del estudiante y después comprueba que el ID del curso sea mayor que cero 
        //si ambos son válidos, llama a inscripcionNegocio.cancelarInscripcion y devuelve el resultado

    private void validarIdEstudiante(int idEstudiante) {
        if (idEstudiante <= 0) {
            throw new IllegalArgumentException(
                    "El estudiante no es válido."
            );
        } // este método privado revisa que el ID del estudiante sea positivo
          //se reutiliza en varias operaciones; si el ID no es válido, lanza un error
    }
}
