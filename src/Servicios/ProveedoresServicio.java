/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Servicios;

import Dominio.Cliente;
import Repositorio.IABM;
import Dominio.Proveedor;
import Repositorio.DataBase;
import java.util.ArrayList;

/**
 *
 * @author Agostina
 */
public class ProveedoresServicio implements IABM<Dominio.Proveedor>{

    public String mensaje;

    public String getMensaje() {
        return mensaje;
    }
    @Override
    public boolean alta(Proveedor p) {
        if (p.getDocumento()==null || p.getDocumento().isEmpty()) {
            mensaje="Debe ingresar un DNI";
            return false;
        }
        for (Proveedor recorrido : DataBase.proveedores) {
            if (recorrido.getDocumento().equals(p.getDocumento())) {
                mensaje="Ya existe el proveedor";
                return false;
            }
        }
        if (p.getNombre()==null || p.getNombre().isEmpty()) {
            mensaje="Debe ingresar un NOMBRE";
            return false;
            
        }
        if (p.getApellido()==null||p.getApellido().isEmpty()) {
            mensaje="Debe ingresar un APELLIDO";
            return false;
        }
        if (p.getDireccion()== null || p.getDireccion().isEmpty()) {
            mensaje="Debe ingresar una DIRECCION";
            return false;
        }
         if (p.getTelefono()== null || p.getTelefono().isEmpty()) {
            mensaje="Debe ingresar un TELEFONO ";
            return false;
        }
        
        
        p.setIdProvedor(DataBase.idProveedor);
        DataBase.idProveedor++;
        DataBase.proveedores.add(p);
        mensaje="Proveedor creado con exito";
        return true;
       
       
    }

    @Override
    public boolean baja(int id) {
        for (Proveedor recorrido : DataBase.proveedores) {
            if (recorrido.getIdProvedor()== id) {
                if (!recorrido.estadoActivo()) {
                    mensaje="Provedor ya esta INACTIVO";
                    return false;
                }
                recorrido.setEstado(false);
                mensaje="Proveedor dado DE BAJA";
                  return true;
            }
          
        }
        
        mensaje = "No se encontró un proveedor";
        return false;
       
    }

    @Override
    public boolean modificar(Proveedor p) {
        if (p.getDocumento() == null || p.getDocumento().isEmpty()) {
            mensaje = "Debe ingresar un DNI";
            return false;
        }

        if (p.getNombre() == null || p.getNombre().isEmpty()) {
            mensaje = "Debe ingresar un NOMBRE";
            return false;
        }

        if (p.getApellido() == null || p.getApellido().isEmpty()) {
            mensaje = "Debe ingresar un APELLIDO";
            return false;
        }

        if (p.getDireccion() == null || p.getDireccion().isEmpty()) {
            mensaje = "Debe ingresar una DIRECCION";
            return false;
        }

        if (p.getTelefono() == null || p.getTelefono().isEmpty()) {
            mensaje = "Debe ingresar un TELEFONO";
            return false;
        }

        for (Proveedor recorrido : DataBase.proveedores) {
            if (recorrido.getDocumento().equals(p.getDocumento())
                    && recorrido.getIdProvedor()!= p.getIdProvedor()) {
                mensaje = "Ya existe otro provedor con ese DNI";
                return false;
            }
        }
      
        for (Proveedor recorrido : DataBase.proveedores) {
            if (recorrido.getIdProvedor()== p.getIdProvedor()) {

                recorrido.setNombre(p.getNombre());
                recorrido.setApellido(p.getApellido());
                recorrido.setDocumento(p.getDocumento());
                recorrido.setDireccion(p.getDireccion());
                recorrido.setTelefono(p.getTelefono());
                

                mensaje = "Provedor modificado correctamente.";
                return true;
            }
        }

        mensaje = "No se encontro provedor para modificar";
        return false;
    }
     
    
    @Override
    public ArrayList<Proveedor> listar() {
        return DataBase.proveedores;
    }
    
    @Override
    public Proveedor buscar(String documento) {
        if (documento == null || documento.isEmpty()) {
            mensaje = "Debe ingresar un DOCUMENTO";
            return null;
        }

        for (Proveedor p : DataBase.proveedores) {
            if (documento.equals(p.getDocumento())) {
                return p;
            }
        }

        mensaje = "Proveedor no encontrado";
        return null;
    }
}
