package dao;

import config.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import modelo.Curso;

public class CursoDAO implements ICursoOperaciones { //Consulta todos los cursos en la base de datos y devuelve una lista de objetos Curso(paquete modelo)

    @Override //indica que este método implementa o reemplaza uno definido en una interfaz o clase padre
    public List<Curso> listarTodos() throws SQLException { //devuelve una lista de cursos y tambipen se coloca una excepción de error al consultar la base de datos
        String sql = "SELECT id_curso, nombre_curso, descripcion, id_profesor " //prepara la consulta SQL y pide id nombre, descripción y profesor de cada fila de la tabla Cursos
                   + "FROM cursos";

        List<Curso> cursos = new ArrayList<>(); // Crea una lista vacía donde se van a guardar los cursos encontrados

        try (Connection conexion = Conexion.getConexion();
             PreparedStatement consulta = conexion.prepareStatement(sql);
             ResultSet resultado = consulta.executeQuery()) { //todo esto abre la conexión, prepara la consulta y la ejecuta y el try se encarga de cerrar auomáticamente la conexión
            // y los objetos usados al terminar
            while (resultado.next()) { //recorre los resultados una fila a la vez, next hace que evance a la siguiente fila y devuelve false cuando ya no quedan más
                Curso curso = new Curso(
                    resultado.getInt("id_curso"),
                    resultado.getString("nombre_curso"),
                    resultado.getString("descripcion"),
                    resultado.getInt("id_profesor")
                ); //Todo esto toma los valores de la fila y crea un objeto Curso

                cursos.add(curso); //agrega el curso creado a la lista
            }
        }

        return cursos; //devuelve la lista con todos los cursos consultados, si no había cursos devuelve una lista vacía
    }
    
    
    //Los métodos a continuación permiten consultar los cursos de un profesor, crear un curso, actualizarlo y eliminarlo
    @Override
    public List<Curso> listarPorProfesor(int idProfesor) throws SQLException { //recibe el id del profesor y devuelve una lista con sus cursos
        String sql = "SELECT id_curso, nombre_curso, descripcion, id_profesor " //Prepara una consulta cuyo ip profesos coincida con el valor indicado
                   + "FROM cursos WHERE id_profesor = ?"; //el ? es un espacio para este valor

        List<Curso> cursos = new ArrayList<>(); //Crea la lista vacía para guardar los cursos encontrados

        try (Connection conexion = Conexion.getConexion();
             PreparedStatement consulta = conexion.prepareStatement(sql)) { //Abre la conexión a la base de datos y prepara la consulta

            consulta.setInt(1, idProfesor); //reemplaza el primer ? de la consulta por el ID del profesor

            try (ResultSet resultado = consulta.executeQuery()) { //el try y while ejecuta la consulta y recorre las filas encontradas una por una, luego dentro del ciclo
                // se crea un objeto Curso con los datos de la fila y se agrefa a cursos igual que el étodo anterior
                while (resultado.next()) {
                    Curso curso = new Curso(
                        resultado.getInt("id_curso"),
                        resultado.getString("nombre_curso"),
                        resultado.getString("descripcion"),
                        resultado.getInt("id_profesor")
                    );

                    cursos.add(curso);
                }
            }
        }

        return cursos; //devuelve la lista con todos los cursos de ese profesor, si no había cursos devuelve una lista vacía
    }

    @Override
    public boolean crear(Curso curso) throws SQLException { //Recibe el objeto curso con los datos del nuevo curso e indica si se pudo guardar
        String sql = "INSERT INTO cursos "
                   + "(nombre_curso, descripcion, id_profesor) "
                   + "VALUES (?, ?, ?)"; // prepara la instrucción para insertar un curso, y la base de datos genera el ID del curso

        try (Connection conexion = Conexion.getConexion();
             PreparedStatement consulta = conexion.prepareStatement(sql)) {

            consulta.setString(1, curso.getNombreCurso());
            consulta.setString(2, curso.getDescripcion());
            consulta.setInt(3, curso.getIdProfesor()); // en todo esto coloca en cada ? los valores tomados del objeto Curso

            return consulta.executeUpdate() > 0; //devuelve true si se modificó al menos una fila, si no devuelve false
        }
    }

    @Override
    public boolean actualizar(Curso curso) throws SQLException { //Recibe el objeto curso con los datos que se vayan a guardar y devuelve si se actualizó algún curso
        String sql = "UPDATE cursos "
                   + "SET nombre_curso = ?, descripcion = ?, id_profesor = ? "
                   + "WHERE id_curso = ?"; // en todo esto se  prepara una instrucción para cambiar el nombre, descripción y profesor del curos que tenga el ID indicado

        try (Connection conexion = Conexion.getConexion();
             PreparedStatement consulta = conexion.prepareStatement(sql)) {

            consulta.setString(1, curso.getNombreCurso());
            consulta.setString(2, curso.getDescripcion());
            consulta.setInt(3, curso.getIdProfesor());
            consulta.setInt(4, curso.getIdCurso()); // completa los espacios de la consulta con los datos del objeto y el último valor identifica cuál curso se debe actualizar

            return consulta.executeUpdate() > 0; // Ejecuta la actualización y devuelve true si se modificó al menos una fila
        }
    }

    @Override
    public boolean eliminar(int idCurso) throws SQLException { // prepara una instrucción para borrar el curso que coincida con ese ID
        String sql = "DELETE FROM cursos WHERE id_curso = ?";

        try (Connection conexion = Conexion.getConexion();
             PreparedStatement consulta = conexion.prepareStatement(sql)) {

            consulta.setInt(1, idCurso); // Reemplaza el ? por el ID recibido

            return consulta.executeUpdate() > 0; // Ejecuta la eliminación y devuelve true si se eliminó al menos un curso.
        }
    }
}
