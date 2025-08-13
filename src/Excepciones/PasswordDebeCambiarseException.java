package excepciones;

public class PasswordDebeCambiarseException extends SistemaException {
    public PasswordDebeCambiarseException(String idUsuario) {
        super("El usuario " + idUsuario + " debe cambiar su contraseña antes de continuar", 
              "ERR-AUTH-004");
    }
}