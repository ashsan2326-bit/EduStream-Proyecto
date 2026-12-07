package dao;

import config.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import modelo.Estudiante;
import modelo.Profesor;
import modelo.Usuario;

public class UsuarioDAO {
    //Este métoo busca un usuiario con el correo y la contraseña recibidos y si encuentra uno, crea y devuelve un objeto Estudiante o Profesor según su rol

    public Usuario validarLogin(String email, String password)
            throws SQLException { // Recibe el correo y la contraseña, devuelve un objeto de tipo Usuario
        //(que puede ser un estudiante o un profesor)o null si no encuentra una coincidencia.

        String sql = "SELECT id_usuario, nombre, email, password, rol "
                   + "FROM usuarios "
                   + "WHERE email = ? AND password = ?"; //Prepara una consulta que busca en usuarios una fila donde coincidan el correo y la contraseña
        //los signos ? son espacios para los valores que se proporcionarán

        try (Connection conexion = Conexion.getConexion();
             PreparedStatement consulta = conexion.prepareStatement(sql)) { //abre la conexión a la base de datos y prepara la consulta
            //al terminar el bloque, Java cierra automáticamente los recursos

            consulta.setString(1, email);
            consulta.setString(2, password); //coloca el correo en el primer ? y la contraseña en el segundo

            try (ResultSet resultado = consulta.executeQuery()) { // ejecuta la consulta y guarda las filas encontradas en resultado

                if (!resultado.next()) {
                    return null; //intenta avanzar a la primera fila. Si no hay ninguna coincidencia, no se encontró un usuario con esos datos, así que devuelve null
                }

                int id = resultado.getInt("id_usuario");
                String nombre = resultado.getString("nombre");
                String correo = resultado.getString("email");
                String clave = resultado.getString("password");
                String rol = resultado.getString("rol"); // lee de la fila los datos del usuario y los guarda en variables

                if ("ESTUDIANTE".equals(rol)) {
                    return new Estudiante(id, nombre, correo, clave); //Si el rol es ESTUDIANTE, crea y devuelve un objeto Estudiante con los datos obtenidos
                }

                if ("PROFESOR".equals(rol)) {
                    return new Profesor(id, nombre, correo, clave);  //Si el rol es PROFESOR, crea y devuelve un objeto Profesor.
                }

                return null; // Si el rol no coincide con ninguno de los dos casos, devuelve null
            }
        }
    }
}
