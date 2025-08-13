/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;


public class Ticket {
    private int id;
    private String titulo;
    private String descripcion;
    private String fecha_creacion;
    private String fecha_cierre;
    private EstadoTicket estado;
    private Trabajador creador;
    private Tecnico tecnicoActual;
    private Tecnico tecnicoAnterior;

    public Ticket(int id, String titulo, String descripcion, String fecha_creacion, String fecha_cierre, Tecnico tecnicoActual,Tecnico tecnicoAnterior, EstadoTicket estado, Trabajador creador) {
        this.id = id;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.fecha_creacion = fecha_creacion;
        this.fecha_cierre = fecha_cierre;
        this.estado = estado;
        this.creador = creador;
        this.tecnicoActual = tecnicoActual;
        this.tecnicoAnterior = tecnicoAnterior;
    }
    
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public void setEstado(EstadoTicket estado) {
        this.estado = estado;
    }
    public EstadoTicket getEstado() { 
        return estado; 
    }
    public void asignarTecnico(Tecnico tecnico) { 
        this.tecnicoActual = tecnico;
    }
    public Tecnico getTecnicoActual() {
        return tecnicoActual;
    }
    public Trabajador getCreador() { 
        return creador;
    }

    public String getDescripcion() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public String getTitulo() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}