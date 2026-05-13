/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dominio;

/**
 *
 * @author Agostina
 */
public class Administrador extends Persona{
    
    private int idAdmin;

    public Administrador(int idAdmin, String nombre, String apellido, String documento, String direccion, String telefono, boolean estado) {
        super(nombre, apellido, documento, direccion, telefono, estado);
        this.idAdmin = idAdmin;
    }

    public int getIdAdmin() {
        return idAdmin;
    }

    public void setIdAdmin(int idAdmin) {
        this.idAdmin = idAdmin;
    }

    
}
