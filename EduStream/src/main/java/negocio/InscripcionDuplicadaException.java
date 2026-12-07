package negocio;

// Esta clase crea un tipo de error propio para avisar cuando alguien intenta inscribirse dos veces en el mismo curso.

public class InscripcionDuplicadaException extends Exception { // extender Exception, se convierte en una excepción comprobada: 
//el código que la use debe capturarla o indicar que puede ocurrir

    public InscripcionDuplicadaException(String mensaje) {
        super(mensaje);
    }
} // Constructor de la excepción. Recibe un mensaje y super(mensaje) se lo pasa a la clase Exception, para que luego pueda mostrarse o consultarse
