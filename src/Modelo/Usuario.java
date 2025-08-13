/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

public abstract class Usuario {
    protected String id;
    protected String password;
    protected String nombre;
    protected String email;
    protected int id_rol;
    protected boolean debeCambiarClave;
    protected boolean isBloqueado;
    
    

    public Usuario(String id) {
        this.id = id;
        this.password = id;
        this.debeCambiarClave = true;
    }

    public abstract void mostrarMenu();
    public String getId() {
        return id; 
    }

    public String getNombre() {
        return nombre;
    }

    public String getEmail() {
        return email;
    }

    public int getId_rol() {
        return id_rol;
    }

    public boolean isBloqueado() {
        return isBloqueado;
    }
    
    public String getPassword() { 
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    public boolean debeCambiarClave() {
        return debeCambiarClave;
    }
    public void setDebeCambiarClave(boolean valor) {
        this.debeCambiarClave = valor;
    }
}
