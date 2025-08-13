package controlador;

import modelo.*;
import Excepciones.DataAccessException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class EstadoDAO {
    private static final Logger LOGGER = Logger.getLogger(EstadoDAO.class.getName());
    
    public List<EstadoTicket> obtenerTodosEstados() throws DataAccessException {
        List<Estado> estados = new ArrayList<>();
        String sql = "SELECT * FROM estados";
        
        try (Connection conn = ConexionBD.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                estados.add(new Estado(
                    rs.getInt("id_estado"),
                    rs.getString("nombre_estado"),
                    rs.getString("descripcion")
                ));
            }
            return estados;
            
        } catch (SQLException e) {
            String errorMsg = "Error al obtener estados de la base de datos";
            LOGGER.log(Level.SEVERE, errorMsg, e);
            throw new DataAccessException(errorMsg, e);
        }
    }
}