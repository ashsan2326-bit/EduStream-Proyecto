package modelo;
// Estudiante hereda de Usuario los datos comunes y define su rol devolviendo ESTUDIANTE
public class Estudiante extends Usuario {

    public Estudiante() { //Es el constructor vacío, permite crear un objeto Estudiante sin asignarle datos de inmediato
    }

    public Estudiante(int id, String nombre, String email, String password) {
        super(id, nombre, email, password); //es el constructor que recibe los datos del estudiante. super llama al constructor de Usuario, 
        //que guarda el id, el nombre, el correo y la contraseña
    }

    @Override // indica que esta clase implementa el método abstracto getRol() declarado en Usuario. 
   
    public String getRol() {
        return "ESTUDIANTE";
    }
}  //el método devuelve el texto "ESTUDIANTE" para identificar el rol de este usuario.
