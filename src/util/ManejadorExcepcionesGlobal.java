package util;

import excepciones.*;
import javax.swing.*;

public class ManejadorExcepcionesGlobal implements Thread.UncaughtExceptionHandler {
    
    @Override
    public void uncaughtException(Thread t, Throwable e) {
        e.printStackTrace(); // Log en consola
        
        String mensajeUsuario;
        String titulo = "Error";
        
        if (e instanceof SistemaException) {
            SistemaException se = (SistemaException) e;
            mensajeUsuario = se.getMessage();
            titulo = "Error " + se.getCodigoError();
        } else if (e instanceof SQLException) {
            mensajeUsuario = "Error de base de datos. Contacte al administrador.";
        } else {
            mensajeUsuario = "Error inesperado: " + e.getMessage();
        }
        
        // Mostrar en interfaz gráfica
        SwingUtilities.invokeLater(() -> {
            JOptionPane.showMessageDialog(
                null,
                mensajeUsuario,
                titulo,
                JOptionPane.ERROR_MESSAGE
            );
        });
        
        // Registrar en archivo de log
        Logger.registrarError(e);
    }
    
    public static void configurar() {
        Thread.setDefaultUncaughtExceptionHandler(new ManejadorExcepcionesGlobal());
    }
}