package excepciones;

public class UsuarioBloqueadoException extends SistemaException {
    public UsuarioBloqueadoException(String idUsuario) {
        super("El usuario " + idUsuario + " está bloqueado en el sistema", 
              "ERR-AUTH-003");
    }
}