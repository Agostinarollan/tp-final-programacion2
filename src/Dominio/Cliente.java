/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dominio;

public class Cliente extends Persona {
    private int idCliente;
    private String provincia;

    public Cliente(int idCliente, String provincia, String nombre, String apellido, String documento, String direccion, String telefono, boolean estado) {
        super(nombre, apellido, documento, direccion, telefono, estado);
        this.idCliente = idCliente;
        this.provincia = provincia;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public String getProvincia() {
        return provincia;
    }

    public void setProvincia(String provincia) {
        this.provincia = provincia;
    }

   
   
}
