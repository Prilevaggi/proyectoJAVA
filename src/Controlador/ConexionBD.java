package Controlador;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ConexionBD {
    private static final Logger LOGGER = Logger.getLogger(ConexionBD.class.getName());
    
    // Configuración mejorada con parámetros adicionales
    private static final String URL = "jdbc:mysql://localhost:3306/tickets?"
            + "useSSL=false&"
            + "serverTimezone=UTC&"
            + "autoReconnect=true&"
            + "allowPublicKeyRetrieval=true";
    
    private static final String USUARIO = "root";
    private static final String CLAVE = "";

    static {
        cargarDriver();
    }
    
    private static void cargarDriver() {
        try {
            // Nueva forma recomendada de cargar el driver en MySQL Connector/J 8.0+
            DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());
            LOGGER.log(Level.INFO, "Driver MySQL cargado correctamente");
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "ERROR CRÍTICO: No se pudo registrar el driver JDBC", e);
            throw new ExceptionInInitializerError("No se pudo cargar el driver JDBC: " + e.getMessage());
        }
    }
    
    public static Connection getConnection() throws SQLException {
        try {
            Connection conexion = DriverManager.getConnection(URL, USUARIO, CLAVE);
            LOGGER.log(Level.FINE, "Conexión establecida correctamente");
            return conexion;
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error al establecer conexión con la BD", e);
            throw new SQLException("""
                                   No se pudo conectar a la base de datos. Verifique:
                                   1. Que el servidor MySQL est\u00e9 corriendo
                                   2. Que la base de datos 'tickets' exista
                                   3. Que el usuario y contrase\u00f1a sean correctos
                                   Detalle t\u00e9cnico: """ + e.getMessage());
        }
    }
    
    public static boolean probarConexion() {
        try (Connection conn = getConnection()) {
            boolean valida = conn != null && !conn.isClosed();
            LOGGER.log(Level.INFO, "Prueba de conexi\u00f3n: {0}", valida ? "ÉXITO" : "FALLÓ");
            return valida;
        } catch (SQLException e) {
            LOGGER.log(Level.WARNING, "La prueba de conexión falló", e);
            return false;
        }
    }
}