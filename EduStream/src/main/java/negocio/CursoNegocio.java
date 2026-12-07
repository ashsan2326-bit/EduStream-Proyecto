package negocio;

import dao.CursoDAO;
import java.sql.SQLException;
import java.util.List;
import modelo.Curso;
//CursoNegocio recibe las operaciones de cursos, valida los datos y luego delega las consultas o cambios a CursoDAO
//Por ejemplo, antes de crear o actualizar, revisa que el curso tenga información válida

public class CursoNegocio {

    private final CursoDAO cursoDAO; // Declara una referencia a CursoDAO, final significa que, una vez asignada, esa referencia no se puede cambiar

    public CursoNegocio() {
        cursoDAO = new CursoDAO(); // Es el constructor,crea el objeto CursoDAO que esta clase usará para consultar y modificar los cursos.
    }

    public List<Curso> listarCursos() throws SQLException {
        return cursoDAO.listarTodos(); //  Pide al DAO todos los cursos y devuelve la lista
    }

    public List<Curso> listarCursosDelProfesor(int idProfesor) // Pide al DAO los cursos asociados al profesor indicado y devuelve la lista.
            throws SQLException {
        return cursoDAO.listarPorProfesor(idProfesor);
    }

    public boolean crearCurso(Curso curso) throws SQLException { // 
        validarCurso(curso);
        return cursoDAO.crear(curso);
    } //Primero valida los datos del curso. Si pasan las validaciones, los envía al DAO para guardarlos. Devuelve el resultado de esa operación.

    public boolean actualizarCurso(Curso curso) throws SQLException {
        validarCurso(curso); // Valida el curso antes de intentar actualizarlo

        if (curso.getIdCurso() <= 0) {
            throw new IllegalArgumentException("El ID del curso no es válido.");
        } // comprueba que el ID sea mayor que cero, si no lo es, lanza un error y no continúa con la actualización

        return cursoDAO.actualizar(curso); // Si las validaciones pasan, pide al DAO que actualice el curso y devuelve el resultado.
    }

    public boolean eliminarCurso(int idCurso) throws SQLException { // Recibe el ID del curso que se quiere eliminar.
        if (idCurso <= 0) {
            throw new IllegalArgumentException("El ID del curso no es válido.");
        } // Verifica que el id sea válido, si es cero o negativo, lanza un error.

        return cursoDAO.eliminar(idCurso); // Si el id es válido, pide al DAO que elimine el curso
    }

    private void validarCurso(Curso curso) { // declara un método privado que revisa los datos del curso. Solo se usa dentro de CursoNegocio
        if (curso == null) {
            throw new IllegalArgumentException("El curso no puede estar vacío.");
        } // Comprueba que se haya recibido un objeto Curso. Si es null, lanza un error

        if (curso.getNombreCurso() == null
                || curso.getNombreCurso().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "El nombre del curso es obligatorio."
            );
        } // Comprueba que el nombre exista y no esté vacío ni contenga solo espacios, trim() elimina los espacios al principio y al final del texto

        if (curso.getIdProfesor() <= 0) {
            throw new IllegalArgumentException(
                    "El curso debe tener un profesor válido."
            );
        } // Comprueba que el curso tenga un ID de profesor mayor que cero.

        curso.setNombreCurso(curso.getNombreCurso().trim()); // Guarda el nombre sin espacios al inicio ni al final

        if (curso.getDescripcion() != null) {
            curso.setDescripcion(curso.getDescripcion().trim());
        } // Si la descripción existe, también elimina sus espacios iniciales y finales. Si es null, deja ese valor como está
    }
}
