/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;
public class Administrador extends Usuario {
    private static Administrador instancia;

    private Administrador(String id) {
        super(id);
    }

    public static Administrador getInstancia(String id) {
        if (instancia == null) instancia = new Administrador(id);
        return instancia;
    }

    @Override
    public void mostrarMenu() {
        System.out.println("Menú del Administrador:");
        System.out.println("1. Crear Usuario");
        System.out.println("2. Desbloquear Técnico");
        // más opciones...
    }
}
