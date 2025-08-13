package controlador;

import excepciones.TecnicoSaturadoException;
import excepciones.TicketNoDisponibleException;
import modelo.Ticket;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import modelo.EstadoTicket;

public class TicketDAO {
    public boolean crearTicket(Ticket ticket) {
        String sql = "INSERT INTO tickets (titulo, descripcion, id_creador, id_estado) VALUES (?, ?, ?, ?)";
        
        try (Connection conn = ConexionBD.conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setString(1, ticket.getTitulo());
            pstmt.setString(2, ticket.getDescripcion());
            pstmt.setString(3, ticket.getCreador().getNombre());
            pstmt.setInt(4, ticket.getEstado().compareTo(EstadoTicket.ATENDIDO));
            
            int affectedRows = pstmt.executeUpdate();
            
            if (affectedRows > 0) {
                try (ResultSet rs = pstmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        ticket.setId(rs.getInt(1));
                    }
                }
                return true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean asignarTicket(int idTicket, String idTecnico) throws TecnicoSaturadoException, TicketNoDisponibleException {
            // Verificar si el técnico ya tiene 3 tickets
        int ticketsActivos = contarTicketsActivosTecnico(idTecnico);
        if (ticketsActivos >= 3) 
            throw new TecnicoSaturadoException(idTecnico, ticketsActivos);
        return false;
        }

        // Verificar si el ticket está disponible
        String estadoActual = obtenerEstadoTicket();
        if (!"No atendido".equals(estadoActual)) {
            throw new TicketNoDisponibleException(idTicket, estadoActual);
        }
        String sql = "UPDATE tickets SET id_tecnico = ?, id_estado = ? WHERE id_ticket = ?";
        
        try (Connection conn = ConexionBD.conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, idTecnico);
            pstmt.setInt(2, 2); // Estado "Atendido"
            pstmt.setInt(3, idTicket);
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Ticket> obtenerTicketsPorUsuario(String idUsuario, int idRol) {
        List<Ticket> tickets = new ArrayList<>();
        String sql;
        
        if (idRol == 2) { // Técnico
            sql = "SELECT * FROM tickets WHERE id_tecnico = ? AND id_estado IN (2, 3)"; // Atendido o Resuelto
        } else { // Trabajador
            sql = "SELECT * FROM tickets WHERE id_creador = ? AND id_estado != 4"; // Todos excepto Finalizado
        }
        
        try (Connection conn = ConexionBD.conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, idUsuario);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Ticket ticket;
                ticket = new Ticket(
                        rs.getInt("id_ticket"),
                        rs.getString("titulo"),
                        rs.getString("descripcion"),
                        rs.getString("fecha_creacion"),
                        rs.getString("id_creador"),
                        rs.getString("id_tecnico"),
                        rs.getInt("id_estado"),
                        rs.getString("fecha_cierre"),
                        rs.getString("id_tecnico_anterior")
                );
                tickets.add(ticket);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return tickets;
    }

    public List<Ticket> obtenerTicketsPendientes() {
        List<Ticket> tickets = new ArrayList<>();
        String sql = "SELECT * FROM tickets WHERE id_estado = 1"; // No atendido
        
        try (Connection conn = ConexionBD.conectar();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Ticket ticket = new Ticket(
                    rs.getInt("id_ticket"),
                    rs.getString("titulo"),
                    rs.getString("descripcion"),
                    rs.getString("creador"),
                    null, // No tiene técnico asignado
                    rs.getInt("id_categoria"),
                    1, // Estado No atendido
                    rs.getTimestamp("fecha_creacion"),
                    null, // No tiene fecha de cierre
                    null // No tiene técnico anterior
                );
                tickets.add(ticket);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return tickets;
    }

    // Más métodos para cambiar estados, reabrir tickets, etc.

    private int contarTicketsActivosTecnico(String idTecnico) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private String obtenerEstadoTicket(int idTicket) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}