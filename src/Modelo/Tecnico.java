/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

public class Tecnico extends Usuario {
    private int ticketsActivos;
    private int fallas;
    private int marcas;

    public Tecnico(String id) {
        super(id);
        this.ticketsActivos = 0;
        this.fallas = 0;
        this.marcas = 0;
    }

    @Override
    public void mostrarMenu() {
        System.out.println("Menú de Técnico:");
        System.out.println("1. Ver Tickets Pendientes");
        System.out.println("2. Marcar Ticket como Resuelto");
        // más opciones...
    }

    public int getTicketsActivos() { 
        return ticketsActivos;
    }
    public void incrementarTickets() { 
        ticketsActivos++;
    }
    public void decrementarTickets() { 
        ticketsActivos--;
    }
    public int getFallas() {
        return fallas;
    }
    public void agregarFalla() { 
        fallas++;
    }
    public void limpiarFalla() { 
        if (fallas > 0) 
            fallas--; 
    }
    public int getMarcas() { 
        return marcas; 
    }
    public void agregarMarca() {
        marcas++;
    }
    public void limpiarMarca() {
        if (marcas > 0)
            marcas--;
    }
    
}
