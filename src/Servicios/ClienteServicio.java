/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Servicios;

import Dominio.Cliente;
import Repositorio.IABM;
import Repositorio.DataBase;
import java.util.ArrayList;


/**
 *
 * @author Agostina
 */
public class ClienteServicio implements IABM<Dominio.Cliente>{

    public String mensaje;

    public String getMensaje() {
        return mensaje;
    }
    
    @Override
    public boolean alta(Cliente c) {
        if (c.getDocumento()==null || c.getDocumento().isEmpty()) {
            mensaje="Debe ingresar un DNI";
            return false;
        }
        for (Cliente recorrido : DataBase.clientes) {
            if (recorrido.getDocumento().equals(c.getDocumento())) {
                mensaje="Ya existe el cliente";
                return false;
            }
        }
        if (c.getNombre()==null || c.getNombre().isEmpty()) {
            mensaje="Debe ingresar un NOMBRE";
            return false;
            
        }
        if (c.getApellido()==null||c.getApellido().isEmpty()) {
            mensaje="Debe ingresar un APELLIDO";
            return false;
        }
        if (c.getDireccion()== null || c.getDireccion().isEmpty()) {
            mensaje="Debe ingresar una DIRECCION";
            return false;
        }
         if (c.getTelefono()== null || c.getTelefono().isEmpty()) {
            mensaje="Debe ingresar un TELEFONO ";
            return false;
        }
         if (c.getProvincia()== null || c.getProvincia().isEmpty()) {
            mensaje="Debe ingresar una PROVINCIA ";
            return false;
        }
        
        c.setIdCliente(DataBase.idCliente);
        DataBase.idCliente++;
        DataBase.clientes.add(c);
        mensaje="Cliente creado con exito";
        return true;
       
       
    }
    

    @Override
    public boolean baja(int id) {
        for (Cliente recorrido : DataBase.clientes) {
            if (recorrido.getIdCliente()== id) {
                if (!recorrido.estadoActivo()) {
                    mensaje="Cliente ya esta INACTIVO";
                    return false;
                }
                recorrido.setEstado(false);
                mensaje="Cliente dado DE BAJA";
                  return true;
            }
          
        }
        
        mensaje = "No se encontró un cliente";
        return false;
       
    }

    @Override
    public boolean modificar(Cliente c) {

     
        if (c.getDocumento() == null || c.getDocumento().isEmpty()) {
            mensaje = "Debe ingresar un DNI";
            return false;
        }

        if (c.getNombre() == null || c.getNombre().isEmpty()) {
            mensaje = "Debe ingresar un NOMBRE";
            return false;
        }

        if (c.getApellido() == null || c.getApellido().isEmpty()) {
            mensaje = "Debe ingresar un APELLIDO";
            return false;
        }

        if (c.getDireccion() == null || c.getDireccion().isEmpty()) {
            mensaje = "Debe ingresar una DIRECCION";
            return false;
        }

        if (c.getTelefono() == null || c.getTelefono().isEmpty()) {
            mensaje = "Debe ingresar un TELEFONO";
            return false;
        }

        if (c.getProvincia() == null || c.getProvincia().isEmpty()) {
            mensaje = "Debe ingresar una PROVINCIA";
            return false;
        }

        
        for (Cliente recorrido : DataBase.clientes) {
            if (recorrido.getDocumento().equals(c.getDocumento())
                    && recorrido.getIdCliente() != c.getIdCliente()) {
                mensaje = "Ya existe otro cliente con ese DNI";
                return false;
            }
        }

       
        for (Cliente recorrido : DataBase.clientes) {
            if (recorrido.getIdCliente() == c.getIdCliente()) {

                recorrido.setNombre(c.getNombre());
                recorrido.setApellido(c.getApellido());
                recorrido.setDocumento(c.getDocumento());
                recorrido.setDireccion(c.getDireccion());
                recorrido.setTelefono(c.getTelefono());
                recorrido.setProvincia(c.getProvincia());

                mensaje = "Cliente modificado correctamente.";
                return true;
            }
        }

        mensaje = "No se encontro cliente para modificar";
        return false;
    }


    @Override
    public ArrayList<Cliente> listar() {
        return DataBase.clientes;
    }

    @Override
    public Cliente buscar(String dni) {
     if (dni == null || dni.isEmpty()) {
         mensaje = "Debe ingresar un DNI";
         return null;
     }

     for (Cliente c : DataBase.clientes) {
         if (dni.equals(c.getDocumento())) {
             return c;
         }
     }

     mensaje = "Cliente no encontrado";
     return null;
    }
  }

    

    
