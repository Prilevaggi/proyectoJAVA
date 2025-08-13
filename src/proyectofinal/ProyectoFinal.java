/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyectofinal;


import modelo.*;
import Controlador.*;
import java.sql.Connection;
import java.sql.SQLException;

/**
 *
 * @author prile
 */
public class ProyectoFinal {

       public static void main(String[] args) throws ClassNotFoundException {
        try {
            Connection conexion = ConexionBD.conectar();
            System.out.println("Conexión exitosa a la base de datos");
            Usuario u = UsuarioDAO.buscarPorID("3");
            if (u != null) {
                u.mostrarMenu();
            } else {
                System.out.println("Usuario no encontrado");
            }
        } catch (SQLException e) {
            System.err.println("Error en la aplicación: " + e.getMessage());
        }
    
    }
    
}
