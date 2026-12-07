
package modelo;
//Curso es una clase del modelo que representa un curso con su ID, nombre, descripción y profesor
//Sus atributos son privados y usamos los métodos get y set para consultarlos o cambiarlos
public class Curso {

    private int idCurso;
    private String nombreCurso;
    private String descripcion;
    private int idProfesor;
// estos epresentan el identificador del curso, su nombre, su descripción y el identificador del profesor que lo imparte
    //private hace que esos atributos se consulten o cambien mediante los métodos de la clase.
    
    public Curso() { // es el constructor vacío. Permite crear un objeto Curso sin asignarle datos de inmediato.
    }

    
    public Curso(int idCurso, String nombreCurso, String descripcion, int idProfesor) {
        this.idCurso = idCurso;
        this.nombreCurso = nombreCurso;
        this.descripcion = descripcion;
        this.idProfesor = idProfesor;
    } // Es un constructor con parámetros, crea un curso y asigna de una vez los valores recibidos. this.idCurso se refiere al atributo; idCurso, al parámetro

    public int getIdCurso() {
        return idCurso; // Devuelve el id del curso, los otros métodos get devuelven el nombre, la descripción y el id del profesor
    }

    public void setIdCurso(int idCurso) {
        this.idCurso = idCurso;
    } // Cambia el id del curso, los otros métodos set permiten cambiar el nombre, la descripción y el id del profesor. void indica que estos métodos no devuelven un valor

    public String getNombreCurso() {
        return nombreCurso;
    }

    public void setNombreCurso(String nombreCurso) {
        this.nombreCurso = nombreCurso;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getIdProfesor() {
        return idProfesor;
    }

    public void setIdProfesor(int idProfesor) {
        this.idProfesor = idProfesor;
    }
}
