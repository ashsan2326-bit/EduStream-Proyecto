package modelo;

import java.time.LocalDate;
// Inscripciones es una clase modelo que representa la relación entre un estudiante y un curso, junto con la fecha en que se inscribió
public class Inscripciones { // declara los datos de la inscripción

    private int idInscripcion; //identificados de la inscripción
    private int idEstudiante; //identificador del estudiante
    private int idCurso; //identificador del curso
    private LocalDate fechaInscripcion; //fecha de inscripción, usando LocalDate.

   
    public Inscripciones() { // Es un constructor vacío, permite crear el objeto sin asignar sus datos de inmediato.
    }

    
    public Inscripciones(
            int idInscripcion,
            int idEstudiante,
            int idCurso,
            LocalDate fechaInscripcion) {

        this.idInscripcion = idInscripcion;
        this.idEstudiante = idEstudiante;
        this.idCurso = idCurso;
        this.fechaInscripcion = fechaInscripcion;
    } // Es un constructor con parámetros. Crea una inscripción y asigna los valores recibidos a sus atributos. this se refiere a los atributos del objeto

    public int getIdInscripcion() {
        return idInscripcion; // Devuelve el identificador de la inscripción, los otros métodos get también devuelven el valor de su atributo correspondiente.
    }

    public void setIdInscripcion(int idInscripcion) {
        this.idInscripcion = idInscripcion; // cambia el identificador de la inscripción, los otros métodos set permiten cambiar el ID del estudiante, el ID del curso y la fecha.
    }

    public int getIdEstudiante() {
        return idEstudiante;
    }

    public void setIdEstudiante(int idEstudiante) {
        this.idEstudiante = idEstudiante;
    }

    public int getIdCurso() {
        return idCurso;
    }

    public void setIdCurso(int idCurso) {
        this.idCurso = idCurso;
    }

    public LocalDate getFechaInscripcion() {
        return fechaInscripcion;
    }

    public void setFechaInscripcion(LocalDate fechaInscripcion) {
        this.fechaInscripcion = fechaInscripcion;
    }
}
