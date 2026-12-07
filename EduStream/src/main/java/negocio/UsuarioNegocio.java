package negocio;

import dao.UsuarioDAO;
import java.sql.SQLException;
import modelo.Usuario;

// UsuarioNegocio revisa que el correo y la contraseña se hayan ingresado 
//si están presentes, delega la validación de las credenciales a UsuarioDAO
public class UsuarioNegocio {

    private final UsuarioDAO usuarioDAO; // Declara una referencia a UsuarioDAO, la clase que realiza la consulta a la base de datos

    public UsuarioNegocio() {
        usuarioDAO = new UsuarioDAO();
    } // el constructor crea el objeto UsuarioDAO que usará esta clase

    public Usuario validarLogin(String email, String password)
            throws SQLException { 
        //Recibe el correo y la contraseña, devuelve un objeto Usuario si encuentra una cuenta válida
//puede devolver null si no hay coincidencia

        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "El correo es obligatorio."
            );
        } //omprueba que el correo no sea null, vacío ni esté compuesto solo por espacios
        //trim() elimina los espacios al principio y al final. Si no hay un correo válido, lanza un error

        if (password == null || password.isEmpty()) {
            throw new IllegalArgumentException(
                    "La contraseña es obligatoria."
            );
        } // Comprueba que se haya ingresado una contraseña. Si falta, lanza un error

        return usuarioDAO.validarLogin(email.trim(), password);
    } // Si los datos pasaron las validaciones, envía el correo (sin espacios al principio o al final) 
    //y la contraseña al DAO para verificar el inicio de sesión y devuelve el resultado
}
