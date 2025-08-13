/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;
public class Trabajador extends Usuario {
    public Trabajador(String id) {
        super(id);
    }

    @Override
    public void mostrarMenu() {
        System.out.println("Menú de Trabajador:");
        System.out.println("1. Crear Ticket");
        System.out.println("2. Ver Tickets Pendientes");
        // más opciones...
    }
}
