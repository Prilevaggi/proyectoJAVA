package Controlador;

import Modelo.Categoria;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class CategoriaDAO {
    private static final Logger LOGGER = Logger.getLogger(CategoriaDAO.class.getName());
    
    public List<Categoria> obtenerTodasCategorias() throws SQLException {
        List<Categoria> categorias = new ArrayList<>();
        String sql = "SELECT * FROM categorias";
        
        try (Connection conn = ConexionBD.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                categorias.add(new Categoria(
                    rs.getInt("id_categoria"),
                    rs.getString("nombre_categoria"),
                    rs.getString("descripcion")
                ));
            }
        } catch (SQLException ex) {
            LOGGER.log(Level.SEVERE, "Error al obtener categorías", ex);
            throw ex; // Relanzamos la excepción para manejo superior
        }
        return categorias;
    }
}