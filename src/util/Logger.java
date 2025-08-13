package util;

import excepciones.SistemaException;
import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Logger {
    private static final String ARCHIVO_LOG = "logs/error_log.txt";
    
    public static void registrarError(Throwable e) {
        try {
            File logDir = new File("logs");
            if (!logDir.exists()) {
                logDir.mkdir();
            }
            
            try (PrintWriter out = new PrintWriter(new FileWriter(ARCHIVO_LOG, true))) {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                out.println("\n[" + sdf.format(new Date()) + "]");
                e.printStackTrace(out);
                
                if (e instanceof SistemaException) {
                    SistemaException se = (SistemaException) e;
                    out.println("Código de error: " + se.getCodigoError());
                }
            }
        } catch (IOException ioEx) {
            System.err.println("Error al escribir en el log:");
            ioEx.printStackTrace();
        }
    }
}