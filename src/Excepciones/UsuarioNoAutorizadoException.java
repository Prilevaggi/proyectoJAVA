package excepciones;

/**
 * Excepción lanzada cuando un usuario intenta realizar una acción
 * para la cual no tiene permisos suficientes.
 */
public class UsuarioNoAutorizadoException extends UsuarioException {
    private String idUsuario;
    private String accionIntentada;
    private int rolRequerido;

    public UsuarioNoAutorizadoException(String idUsuario, String accionIntentada) {
        super(String.format("El usuario %s no está autorizado para %s", 
              idUsuario, accionIntentada));
        this.idUsuario = idUsuario;
        this.accionIntentada = accionIntentada;
    }

    public UsuarioNoAutorizadoException(String idUsuario, String accionIntentada, int rolRequerido) {
        super(String.format("El usuario %s no tiene el rol requerido (%d) para %s", 
              idUsuario, rolRequerido, accionIntentada));
        this.idUsuario = idUsuario;
        this.accionIntentada = accionIntentada;
        this.rolRequerido = rolRequerido;
    }

    public String getIdUsuario() {
        return idUsuario;
    }

    public String getAccionIntentada() {
        return accionIntentada;
    }

    public int getRolRequerido() {
        return rolRequerido;
    }

    @Override
    public String getMessage() {
        if (rolRequerido == 0) {
            return String.format("Acceso denegado. El usuario %s no puede %s", 
                   idUsuario, accionIntentada);
        } else {
            return String.format("Se requiere rol %d para %s. Usuario %s no autorizado.", 
                   rolRequerido, accionIntentada, idUsuario);
        }
    }
}