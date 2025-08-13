package excepciones;

/**
 * Excepción lanzada cuando un técnico intenta tomar un nuevo ticket
 * pero ya tiene el máximo permitido (3) asignados.
 */
public class TecnicoSaturadoException extends UsuarioException {
    private String idTecnico;
    private int ticketsActuales;

    public TecnicoSaturadoException(String idTecnico, int ticketsActuales) {
        super(String.format("El técnico %s ya tiene %d tickets asignados (máximo 3)", 
              idTecnico, ticketsActuales));
        this.idTecnico = idTecnico;
        this.ticketsActuales = ticketsActuales;
    }

    public String getIdTecnico() {
        return idTecnico;
    }

    public int getTicketsActuales() {
        return ticketsActuales;
    }

    @Override
    public String getMessage() {
        return String.format("El técnico %s no puede tomar más tickets. Actualmente tiene %d tickets asignados.", 
               idTecnico, ticketsActuales);
    }
}