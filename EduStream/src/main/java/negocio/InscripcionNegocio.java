package negocio;

import dao.InscripcionDAO;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import modelo.Curso;
import modelo.Estudiante;
import modelo.Inscripciones;

//InscripcionNegocio valida los datos y comprueba que la inscripción no exista ya
//si todo está bien, crea el objeto de inscripción y le pide al DAO que lo guarde. También delega las consultas y cancelaciones
public class InscripcionNegocio {

    private final InscripcionDAO inscripcionDAO; // declara la referencia al DAO que se comunicará con la base de datos.

    public InscripcionNegocio() {
        inscripcionDAO = new InscripcionDAO(); // el constructor crea el objeto InscripcionDAO que usará esta clase
    }

    //Inscribir a un estudiante
    public boolean inscribir(int idEstudiante, int idCurso)
            throws SQLException, InscripcionDuplicadaException { 
        // Recibe el ID del estudiante y el ID del curso. Devuelve un valor boolean que indica si se creó la inscripción.
        // También puede producir un error de base de datos o una excepción por inscripción duplicada.

        if (idEstudiante <= 0 || idCurso <= 0) {
            throw new IllegalArgumentException(
                    "Debes seleccionar un estudiante y un curso."
            );
        } // Comprueba que ambos IDs sean positivos. Si alguno no lo es, lanza un error y detiene el método
       

        if (inscripcionDAO.existeInscripcion(idEstudiante, idCurso)) {
            throw new InscripcionDuplicadaException(
                    "El estudiante ya está inscrito en este curso."
            );
        } // Pregunta al DAO si ya existe una inscripción para esa combinación de estudiante y curso
            // Si existe, lanza InscripcionDuplicadaException y no intenta crearla de nuevo

        Inscripciones nuevaInscripcion = new Inscripciones(
                0, //El 0 se usa como ID de inscripción porque normalmente la base de datos genera ese identificador al guardar el registro
                idEstudiante,
                idCurso,
                LocalDate.now()
        ); // Crea un objeto Inscripciones con los IDs recibidos y la fecha actual
        

        return inscripcionDAO.crear(nuevaInscripcion); // Envía el objeto al DAO para guardarlo y devuelve el resultado de esa operación.
    }

    public List<Curso> listarCursosDelEstudiante(int idEstudiante)
            throws SQLException {
        return inscripcionDAO.listarCursosDeEstudiante(idEstudiante);
    } // Pide al DAO los cursos asociados al estudiante y devuelve la lista
    
    
    //Cancelar una inscripción
    public boolean cancelarInscripcion(int idEstudiante, int idCurso)
            throws SQLException {
        return inscripcionDAO.cancelar(idEstudiante, idCurso);
    } // Pide al DAO que elimine la inscripción correspondiente a esos id y devuelve si se eliminó.

    //Listar estudiantes del curso
    public List<Estudiante> listarEstudiantesDelCurso(int idCurso)
            throws SQLException {
        return inscripcionDAO.listarEstudiantesPorCurso(idCurso);
    }
} // Pide al DAO la lista de estudiantes inscritos en el curso y la devuelve
