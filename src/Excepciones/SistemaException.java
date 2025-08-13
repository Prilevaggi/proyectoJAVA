package excepciones;

/**
 * Clase base para todas las excepciones personalizadas del sistema
 */
public class SistemaException extends Exception {
    private final String codigoError;
    
    public SistemaException(String mensaje) {
        super(mensaje);
        this.codigoError = "ERR-000";
    }
    
    public SistemaException(String mensaje, String codigoError) {
        super(mensaje);
        this.codigoError = codigoError;
    }
    
    public SistemaException(String mensaje, String codigoError, Throwable causa) {
        super(mensaje, causa);
        this.codigoError = codigoError;
    }
    
    public String getCodigoError() {
        return codigoError;
    }
    
    @Override
    public String getMessage() {
        return String.format("[%s] %s", codigoError, super.getMessage());
    }
}