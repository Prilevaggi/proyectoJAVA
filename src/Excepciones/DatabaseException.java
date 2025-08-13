package Excepciones;

import excepciones.SistemaException;

public class DatabaseException extends SistemaException {
    private final String consultaSQL;
    
    public DatabaseException(String consultaSQL, SQLException causa) {
        super("Error en operación con la base de datos", "ERR-DB-001", causa);
        this.consultaSQL = consultaSQL;
    }
    
    public String getConsultaSQL() {
        return consultaSQL;
    }
    
    @Override
    public String getMessage() {
        return super.getMessage() + ". Consulta: " + consultaSQL;
    }
}