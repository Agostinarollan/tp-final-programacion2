/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Servicios;
import Dominio.Administrador;
import Dominio.Cliente;
import Dominio.Proveedor;
import Repositorio.IABM;
import Repositorio.DataBase;
import java.util.ArrayList;
/**
 *
 * @author Agostina
 */
public class AdministradorServicio implements IABM<Dominio.Administrador>{
    
    public String mensaje;

    public String getMensaje() {
        return mensaje;
    }
    @Override
    public boolean alta(Administrador a) {

        if (a.getDocumento()==null || a.getDocumento().isEmpty()) {
            mensaje="Debe ingresar un DNI";
            return false;
        }
        for (Administrador recorrido : DataBase.administradores) {
            if (recorrido.getDocumento().equals(a.getDocumento())) {
                mensaje="Ya existe el administrador";
                return false;
            }
        }
        if (a.getNombre()==null || a.getNombre().isEmpty()) {
            mensaje="Debe ingresar un NOMBRE";
            return false;
            
        }
        if (a.getApellido()==null||a.getApellido().isEmpty()) {
            mensaje="Debe ingresar un APELLIDO";
            return false;
        }
        if (a.getDireccion()== null || a.getDireccion().isEmpty()) {
            mensaje="Debe ingresar una DIRECCION";
            return false;
        }
         if (a.getTelefono()== null || a.getTelefono().isEmpty()) {
            mensaje="Debe ingresar un TELEFONO ";
            return false;
        }
        
        
        a.setIdAdmin(DataBase.idAdministrador);
        DataBase.idAdministrador++;
        DataBase.administradores.add(a);
        mensaje="Administrador creado con exito";
        return true; 
    }

    @Override
    public boolean baja(int id) {
        
        for (Administrador recorrido : DataBase.administradores) {
            if (recorrido.getIdAdmin()== id) {
                if (!recorrido.estadoActivo()) {
                    mensaje="Administrador ya esta INACTIVO";
                    return false;
                }
                recorrido.setEstado(false);
                mensaje="Administrador dado DE BAJA";
                  return true;
            }
          
        }
        
        mensaje = "No se encontró un administrador";
        return false;
       
    }
    

    @Override
    public boolean modificar(Administrador a) {

          if (a.getDocumento()==null || a.getDocumento().isEmpty()) {
            mensaje="Debe ingresar un DNI";
            return false;
        }
        for (Administrador recorrido : DataBase.administradores) {
            if (recorrido.getDocumento().equals(a.getDocumento())) {
                mensaje="Ya existe el administrador";
                return false;
            }
        }
        if (a.getNombre()==null || a.getNombre().isEmpty()) {
            mensaje="Debe ingresar un NOMBRE";
            return false;
            
        }
        if (a.getApellido()==null||a.getApellido().isEmpty()) {
            mensaje="Debe ingresar un APELLIDO";
            return false;
        }
        if (a.getDireccion()== null || a.getDireccion().isEmpty()) {
            mensaje="Debe ingresar una DIRECCION";
            return false;
        }
         if (a.getTelefono()== null || a.getTelefono().isEmpty()) {
            mensaje="Debe ingresar un TELEFONO ";
            return false;
        }
         
        for (Administrador recorrido : DataBase.administradores) {
           if (recorrido.getDocumento().equals(a.getDocumento()) && recorrido.getIdAdmin()!= a.getIdAdmin()) {
            mensaje = "Ya existe otro administrador con ese documento";
            return false;
           }
         
        }
        for (Administrador recorrido : DataBase.administradores) {
        if (recorrido.getIdAdmin()== a.getIdAdmin()) {

            recorrido.setNombre(a.getNombre());
            recorrido.setApellido(a.getApellido());
            recorrido.setDocumento(a.getDocumento());
            recorrido.setDireccion(a.getDireccion());
            recorrido.setTelefono(a.getTelefono());
            

            mensaje = "Administrador modificado correctamente.";
            return true;
        }
        }
        mensaje="No se encontro administrador para modificar ";
        return false;
    }
    @Override
    public ArrayList<Administrador> listar() {
        return DataBase.administradores;
    }

    @Override
    public Administrador buscar(String documento) {
        if (documento == null || documento.isEmpty()) {
            mensaje = "Debe ingresar un DOCUMENTO";
            return null;
        }

        for (Administrador a : DataBase.administradores) {
            if (documento.equals(a.getDocumento())) {
                return a;
            }
        }

        mensaje = "Administrador no encontrado";
        return null;
    }
    
}
