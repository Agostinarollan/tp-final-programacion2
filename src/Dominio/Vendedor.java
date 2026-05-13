/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dominio;

/**
 *
 * @author Agostina
 */
public class Vendedor extends Persona {
    private int idVendedor;
    private String provincia;

    public Vendedor(int idVendedor, String provincia, String nombre, String apellido, String documento, String direccion, String telefono, boolean estado) {
        super(nombre, apellido, documento, direccion, telefono, estado);
        this.idVendedor = idVendedor;
        this.provincia = provincia;
    }

    public int getIdVendedor() {
        return idVendedor;
    }

    public void setIdVendedor(int idVendedor) {
        this.idVendedor = idVendedor;
    }

    public String getProvincia() {
        return provincia;
    }

    public void setProvincia(String provincia) {
        this.provincia = provincia;
    }

   
    
}
