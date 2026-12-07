package modelo;
// La clase Usuario es la clase padre para los tipos de usuario del sistema, como Estudiante y Profesor está en el paquete modelo
//Así que básicamente reúne los datos comunes de estudiantes y profesores. Es abstracta porque el sistema crea tipos concretos de usuario, 
//y cada clase hija define su propio rol
public abstract class Usuario { //declara una clase abstracta, sirve como base para otras clases, pero no se puede crear directamente un objeto Usuario.
private int id; 
private String nombre; 
private String email; 
private String rol; 
private String password;
// Declara los atributos del usuario, al ser private, solo se pueden acceder desde esta clase, las otras clases usan métodos como get y set.

    public Usuario() { // Es el constructor vacío. Permite que las clases hijas creen un Usuario sin pasarle datos inicialmente
    }

    public Usuario(int id, String nombre, String email, String password) {
        this.id = id; // this.id se refiere al atributo de la clase y id al parámetro recibido
        this.nombre = nombre;
        this.email = email;
        this.password = password;
    } //Es el constructor que recibe los datos básicos y los asigna a los atributos

    // getId devuelve el ID; setId lo cambia. Los métodos getNombre/`setNombre`, getEmail/`setEmail` y getPassword/`setPassword`
    //hacen lo mismo con sus respectivos atributos.
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public abstract String getRol(); // Declara un método abstracto: aquí solo se indica que debe existir, pero no se escribe su código
    //las clases hijas, como Estudiante y Profesor, deben implementarlo para devolver su rol

} 
