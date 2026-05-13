/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dominio;

/**
 *
 * @author Agostina
 */
public class Proveedor extends Persona {
    
    private int idProvedor;

    public Proveedor(int idProvedor, String nombre, String apellido, String documento, String direccion, String telefono, boolean estado) {
        super(nombre, apellido, documento, direccion, telefono, estado);
        this.idProvedor = idProvedor;
    }

    public int getIdProvedor() {
        return idProvedor;
    }

    public void setIdProvedor(int idProvedor) {
        this.idProvedor = idProvedor;
    }

   
    
}
