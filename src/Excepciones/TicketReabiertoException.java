package excepciones;

public class TicketReabiertoException extends SistemaException {
    private final int idTicket;
    
    public TicketReabiertoException(int idTicket) {
        super("El ticket #" + idTicket + " ha sido reabierto", "ERR-TKT-003");
        this.idTicket = idTicket;
    }
    
    public int getIdTicket() {
        return idTicket;
    }
}