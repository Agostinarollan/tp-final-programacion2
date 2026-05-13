/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Servicios;

import Dominio.Cliente;
import Dominio.Vendedor;
import Repositorio.IABM;
import Repositorio.DataBase;
import java.util.ArrayList;

/**
 *
 * @author Agostina
 */
public class VendedorServicio implements IABM<Dominio.Vendedor>{

    public String mensaje;

    public String getMensaje() {
        return mensaje;
    } 
    @Override
    public boolean alta(Vendedor v) {
       if (v.getDocumento()==null || v.getDocumento().isEmpty()) {
            mensaje="Debe ingresar un DNI";
            return false;
        }
       
       for (Vendedor recorrido : DataBase.vendedores) {
            if (recorrido.getDocumento().equals(v.getDocumento())) {
                mensaje="Ya existe el Vendedor";
                return false;
            }
        }
       if (v.getNombre()==null || v.getApellido().isEmpty()) {
            mensaje="Debe ingresar un NOMBRE";
            return false;
            
        }
        if (v.getDireccion()== null || v.getDireccion().isEmpty()) {
            mensaje="Debe ingresar una DIRECCION";
            return false;
        }
        if (v.getTelefono()== null || v.getTelefono().isEmpty()) {
            mensaje="Debe ingresar un TELEFONO ";
            return false;
        }
        if (v.getProvincia()== null || v.getProvincia().isEmpty()) {
            mensaje="Debe ingresar una PROVINCIA ";
            return false;
        }
        v.setIdVendedor(DataBase.idVendedor);
        DataBase.idVendedor++;
        DataBase.vendedores.add(v);
        mensaje="Vendedor creado con exito";
        return true;

    }

    @Override
    public boolean baja(int id) {
         for (Vendedor recorrido : DataBase.vendedores) {
            if (recorrido.getIdVendedor()== id) {
                if (!recorrido.estadoActivo()) {
                    mensaje="Vendedor ya esta INACTIVO";
                }
                recorrido.setEstado(false);
                mensaje="Vendedor dado DE BAJA";
            }
            return true;
        }
        
        mensaje = "No se encontró un vendedor";
        return false;

    }

   @Override
    public boolean modificar(Vendedor v) {

        if (v.getDocumento() == null || v.getDocumento().isEmpty()) {
            mensaje = "Debe ingresar un DNI";
            return false;
        }

        if (v.getNombre() == null || v.getNombre().isEmpty()) {
            mensaje = "Debe ingresar un NOMBRE";
            return false;
        }

        if (v.getApellido() == null || v.getApellido().isEmpty()) {
            mensaje = "Debe ingresar un APELLIDO";
            return false;
        }

        if (v.getDireccion() == null || v.getDireccion().isEmpty()) {
            mensaje = "Debe ingresar una DIRECCION";
            return false;
        }

        if (v.getTelefono() == null || v.getTelefono().isEmpty()) {
            mensaje = "Debe ingresar un TELEFONO";
            return false;
        }

        if (v.getProvincia() == null || v.getProvincia().isEmpty()) {
            mensaje = "Debe ingresar una PROVINCIA";
            return false;
        }

        
        for (Vendedor recorrido : DataBase.vendedores) {
            if (recorrido.getDocumento().equals(v.getDocumento())
                    && recorrido.getIdVendedor() != v.getIdVendedor()) {
                mensaje = "Ya existe otro vendedor con ese DNI";
                return false;
            }
        }

        
        for (Vendedor recorrido : DataBase.vendedores) {
            if (recorrido.getIdVendedor() == v.getIdVendedor()) {

                recorrido.setNombre(v.getNombre());
                recorrido.setApellido(v.getApellido());
                recorrido.setDocumento(v.getDocumento());
                recorrido.setDireccion(v.getDireccion());
                recorrido.setTelefono(v.getTelefono());
                recorrido.setProvincia(v.getProvincia());

                mensaje = "Vendedor modificado correctamente.";
                return true;
            }
        }

        mensaje = "No se encontro vendedor para modificar";
        return false;
    }

    
    @Override
    public ArrayList<Vendedor> listar() {
        return DataBase.vendedores;
    }

    @Override
    public Vendedor buscar(String documento) {
        if (documento == null || documento.isEmpty()) {
            mensaje = "Debe ingresar un DOCUMENTO";
            return null;
        }

        for (Vendedor v : DataBase.vendedores) {
            if (documento.equals(v.getDocumento())) {
                return v;
            }
        }

        mensaje = "Vendedor no encontrado";
        return null;
    }
}
