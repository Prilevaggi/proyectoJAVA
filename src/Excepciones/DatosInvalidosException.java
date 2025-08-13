package excepciones;

public class DatosInvalidosException extends SistemaException {
    private final String campo;
    
    public DatosInvalidosException(String campo, String mensaje) {
        super("Dato inválido en campo '" + campo + "': " + mensaje, "ERR-VAL-001");
        this.campo = campo;
    }
    
    public String getCampo() {
        return campo;
    }
}