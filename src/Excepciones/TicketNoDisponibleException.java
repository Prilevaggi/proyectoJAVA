package excepciones;

/**
 * Excepción lanzada cuando se intenta operar con un ticket
 * que no está disponible (ya fue tomado, finalizado, etc.)
 */
public class TicketNoDisponibleException extends TicketException {
    private int idTicket;
    private String estadoActual;

    public TicketNoDisponibleException(int idTicket, String estadoActual) {
        super(String.format("El ticket #%d no está disponible (estado actual: %s)", 
              idTicket, estadoActual));
        this.idTicket = idTicket;
        this.estadoActual = estadoActual;
    }

    public int getIdTicket() {
        return idTicket;
    }

    public String getEstadoActual() {
        return estadoActual;
    }

    @Override
    public String getMessage() {
        return String.format("Operación no permitida. El ticket #%d está en estado '%s'", 
               idTicket, estadoActual);
    }
}