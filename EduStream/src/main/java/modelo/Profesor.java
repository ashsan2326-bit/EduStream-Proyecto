package modelo;
// Profesor hereda los datos comunes de Usuario y define su rol como PROFESOR
public class Profesor extends Usuario { // Declara la clase Profesor. extends Usuario significa que hereda de Usuario atributos y métodos comunes, 
    //como el id, el nombre y el correo

    public Profesor() { // es el constructor vacío, permite crear un objeto Profesor sin pasarle datos al momento de crearlo
    }

    public Profesor(int id, String nombre, String email, String password) {
        super(id, nombre, email, password); //es el constructor que recibe los datos del estudiante. super llama al constructor de Usuario, 
        //que guarda el id, el nombre, el correo y la contraseña
    }

    @Override // indica que esta clase implementa el método abstracto getRol() declarado en Usuario.
    public String getRol() {
        return "PROFESOR"; // el método devuelve "PROFESOR" para identificar el rol de este usuario.
    }
}
