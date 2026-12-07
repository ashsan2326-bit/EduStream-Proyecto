package dao;

import config.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import modelo.Curso;
import modelo.Estudiante;
import modelo.Inscripciones;

//InscripcionesDAO se encarga de cosnultar y modificar las inscripciones en la base de datos y usa la tabla inscripciones
//cuando necesita mostrar datos relacionados también consulta la tabla de cursos y usuarios

public class InscripcionDAO { //declara la clase que contiene las operaciones de base de datos relacionadas con las inscripciones

    // Comprueba si el estudiante ya está inscrito en el curso, recibe los id del estudiante y del curso y devuelve true si encuentra una inscripción
    public boolean existeInscripcion(int idEstudiante, int idCurso)
            throws SQLException {

        String sql = "SELECT COUNT(*) FROM inscripciones "
                   + "WHERE id_estudiante = ? AND id_curso = ?"; // prepara una consulta que cuenta las inscripciones que coinciden con esos dos IDs 
        //Los signos ? se completan después con los valores recibidos.

        try (Connection conexion = Conexion.getConexion();
             PreparedStatement consulta = conexion.prepareStatement(sql)) { //todo esto abre la conexión, prepara la consulta y la ejecuta y el try 
            //se encarga de cerrar auomáticamente la conexión

            consulta.setInt(1, idEstudiante);
            consulta.setInt(2, idCurso); // coloca los IDs en el primer y segundo ?

            try (ResultSet resultado = consulta.executeQuery()) {
                resultado.next();
                return resultado.getInt(1) > 0; // lee el resultado del conteo. Si es mayor que cero, devuelve true; si es cero, devuelve false
            }
        }
    }

    // Guarda una inscripción nueva
    public boolean crear(Inscripciones inscripcion) throws SQLException { // recibe un objeto Inscripciones con los datos de la nueva inscripción e indica si pudo guardarla.
        String sql = "INSERT INTO inscripciones "
                   + "(id_estudiante, id_curso, fecha_inscripcion) "
                   + "VALUES (?, ?, ?)"; //preprara el registro con el escutiante, curso y fecha

        LocalDate fecha = inscripcion.getFechaInscripcion();

        if (fecha == null) {
            fecha = LocalDate.now();
        } // obtiene la fecha del objeto. Si no tiene una, usa la fecha actual

        try (Connection conexion = Conexion.getConexion();
             PreparedStatement consulta = conexion.prepareStatement(sql)) {

            consulta.setInt(1, inscripcion.getIdEstudiante());
            consulta.setInt(2, inscripcion.getIdCurso());
            consulta.setDate(3, java.sql.Date.valueOf(fecha)); // completa los tres valores de la consulta. La fecha se convierte al tipo que JDBC puede guardar en SQL

            return consulta.executeUpdate() > 0; // Ejecuta la inserción y devuelve true si se agregó al menos una fila.
        }
    }

    // Consulta las inscripciones del estudiante
    public List<Inscripciones> listarPorEstudiante(int idEstudiante)
            throws SQLException { // Busca y devuelve las inscripciones asociadas a un estudiante

        String sql = "SELECT id_inscripcion, id_estudiante, id_curso, " // pide los datos de inscripción de la tabla inscripciones, filtrando por el id del estudiante
                   + "fecha_inscripcion FROM inscripciones "
                   + "WHERE id_estudiante = ?";

        List<Inscripciones> inscripciones = new ArrayList<>(); //Crea un lista vacía para guardar los objetos Inscripciones que se encuentran en la BD

        try (Connection conexion = Conexion.getConexion();
             PreparedStatement consulta = conexion.prepareStatement(sql)) { //Abre una conexión con la base de datos y prepara la consulta SQL, al terminar el bloque, 
            //Java cierra automáticamente esos recursos.

            consulta.setInt(1, idEstudiante); // Coloca el id del estudiante en el primer ? de la consulta.

            try (ResultSet resultado = consulta.executeQuery()) { //jecuta la consulta y guarda las filas encontradas en resultado
                while (resultado.next()) { //Recorre las filas una por una, cada repetición del ciclo trabaja con una inscripción distinta.
                    java.sql.Date fechaSQL =
                            resultado.getDate("fecha_inscripcion"); // Lee la fecha de inscripción de la fila actual y la guarda en una variable de tipo java.sql.Date.

                    LocalDate fecha = fechaSQL == null
                            ? null
                            : fechaSQL.toLocalDate(); //Convierte la fecha de SQL al tipo LocalDate, que se usa en Java, si no hay fecha en la base de datos, deja fecha como null.

                    Inscripciones inscripcion = new Inscripciones(
                            resultado.getInt("id_inscripcion"),
                            resultado.getInt("id_estudiante"),
                            resultado.getInt("id_curso"),
                            fecha
                    ); // crea un objeto Inscripciones con los datos de la fila actual: id de la inscripción, id del estudiante, id del curso y fecha.

                    inscripciones.add(inscripcion); //agreda el objeto a la lista
                }
            }
        }

        return inscripciones; //al terminar de recorrer los resultados, devuelve la lista
    }

    // Cancela la inscripción de un estudiante en un curso
    //Este método busca la inscripción por el ID del estudiante y el ID del curso, la elimina y devuelve si encontró una fila para borrar
    public boolean cancelar(int idEstudiante, int idCurso)
            throws SQLException {  //recibe id del estudiante y del curso, devuelve un valor true si se eliminó una inscripción y false si no se encontró ninguna

        String sql = "DELETE FROM inscripciones "
                   + "WHERE id_estudiante = ? AND id_curso = ?"; //repara una instrucción para borrar de inscripciones la fila que coincida con ambos id 
        //los signos ? son espacios que se completan con los valores recibidos.

        try (Connection conexion = Conexion.getConexion();
             PreparedStatement consulta = conexion.prepareStatement(sql)) { // Abre una conexión y prepara la instrucción SQL. Al terminar el bloque, 
            //Java cierra automáticamente estos recursos

            consulta.setInt(1, idEstudiante);
            consulta.setInt(2, idCurso); // Coloca el id del estudiante en el primer ? y el id del curso en el segundo.

            return consulta.executeUpdate() > 0; // Ejecuta la instrucción. executeUpdate() devuelve cuántas filas se eliminaron
            //si eliminó más de cero, el método devuelve true.
        }
    }

    // Obtiene los cursos en los que está inscrito un estudiante
    // Este método une los cursos con las inscripciones, filtra por el ID del estudiante y convierte cada resultado en un objeto Curso para devolverlos en una lista
    public List<Curso> listarCursosDeEstudiante(int idEstudiante)
            throws SQLException { // Recibe el id del estudiante y devuelve una lista de objetos Curso.
       
        String sql = "SELECT c.id_curso, c.nombre_curso, " //indica que datos del curso se quiere obtener
                   + "c.descripcion, c.id_profesor "
                   + "FROM cursos c " //consulta la tabla cursos y le da el alias c
                   + "INNER JOIN inscripciones i ON c.id_curso = i.id_curso " //une cursos con inscripciones usando el id de curso, i es el alias de inscripciones
                   + "WHERE i.id_estudiante = ?"; //filtra el resultado para mostrar solo los cursos del estudiante y el id se colocará en ?

        List<Curso> cursos = new ArrayList<>(); //crea una lista vacía para guardar los cursos encontrados

        try (Connection conexion = Conexion.getConexion();
             PreparedStatement consulta = conexion.prepareStatement(sql)) { //Abre una conexión con la base de datos y prepara la consulta 
            //Java cerrará automáticamente estos recursos al terminar el bloque

            consulta.setInt(1, idEstudiante); //coloca el id recibido en el primer ? de la consulta

            try (ResultSet resultado = consulta.executeQuery()) { // Ejecuta la consulta y guarda las filas encontradas en resultado
                while (resultado.next()) { // Recorre los resultados, una fila a la vez.
                    Curso curso = new Curso(
                            resultado.getInt("id_curso"),
                            resultado.getString("nombre_curso"),
                            resultado.getString("descripcion"),
                            resultado.getInt("id_profesor")
                    ); // Crea un objeto Curso con los datos de la fila actual: ID, nombre, descripción e ID del profesor

                    cursos.add(curso); // Agrega ese objeto Curso a la lista
                }
            }
        }

        return cursos; // devuelve la lista con los cursos encontrados, si el estudiante no está inscrito en ninguno, devuelve una lista vacía
    }

    // Obtiene los estudiantes inscritos en un curso
    // relaciona usuarios e inscripciones, filtra por el curso y por el rol de estudiante, y devuelve los resultados como objetos Estudiante
    public List<Estudiante> listarEstudiantesPorCurso(int idCurso)
            throws SQLException { //Recibe el id del curso y devuelve una lista de objetos Estudiante

        String sql = "SELECT u.id_usuario, u.nombre, u.email " // pide id, nombre y correo de cada usuario
                   + "FROM usuarios u " //consulta la tabla usuarios y u es el alias para esa tabla
                   + "INNER JOIN inscripciones i " //une los usuarios con sus inscripciones
                   + "ON u.id_usuario = i.id_estudiante " //relaciona el ID del usuario con el ID del estufiante inscrito
                   + "WHERE i.id_curso = ? AND u.rol = 'ESTUDIANTE'"; //incluye  solo usuarios con el rol de estudiante

        List<Estudiante> estudiantes = new ArrayList<>(); // crea una lista vacía para guardar los estudiantes encontrado

        try (Connection conexion = Conexion.getConexion();
             PreparedStatement consulta = conexion.prepareStatement(sql)) { //Abre la conexión con la base de datos y prepara la consulta. 
            //java cierra automáticamente estos recursos al terminar el bloque

            consulta.setInt(1, idCurso); //  Coloca el id del curso en el primer ? de la consulta

            try (ResultSet resultado = consulta.executeQuery()) { // ejecuta la consulta y recorre las filas encontradas, una por una
                while (resultado.next()) {
                    Estudiante estudiante = new Estudiante(
                            resultado.getInt("id_usuario"),
                            resultado.getString("nombre"),
                            resultado.getString("email"),
                            ""
                    ); // crea un objeto estudiante con el id, el nombre y el correo de la fila actual

                    estudiantes.add(estudiante); // agrega el objeto a la lista
                }
            }
        }

        return estudiantes; //devuelve la lista y s no hay estudiantes inscritos devuelve la lista vacía
    }
}
