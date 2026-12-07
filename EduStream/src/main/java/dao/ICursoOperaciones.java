package dao;

import java.sql.SQLException;
import java.util.List;
import modelo.Curso;

//esta interfaz declara las operaciones disponibles para trabajar con cursos, al final no contiene el código que las ejecuta, porque por ejemplo en Cursos DAO se proporciona 
//al final, establece  qué operaciones debe ofrecer cualquier clase que la implemente
public interface ICursoOperaciones { //se declara la interfaz llamada ICursoOperaciones y define qué métodos debe ofrecer una clase que la implemente
    //Declaración de métodos:
    List<Curso> listarTodos() throws SQLException; //Declara un método para obtener todos los cursos en una lista

    List<Curso> listarPorProfesor(int idProfesor) throws SQLException; //Método que obtiene los cursos asociados al ID de un profesor

    boolean crear(Curso curso) throws SQLException; //método que recibe un curso para crearlo y devuelve true o false según el resultado

    boolean actualizar(Curso curso) throws SQLException; // método que recibe un un curso con sus datos para actualizarlo

    boolean eliminar(int idCurso) throws SQLException; // método para eliminar un curso usando su ID
}
