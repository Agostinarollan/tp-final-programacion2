/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Servicios;

import Dominio.Cliente;
import Dominio.Producto;
import Dominio.Vendedor;
import Repositorio.IABM;
import Repositorio.DataBase;
import java.util.ArrayList;
/**
 *
 * @author Agostina
 */
public class ProductoServicio implements IABM<Dominio.Producto>{

     public String mensaje;

    public String getMensaje() {
        return mensaje;
    }
    @Override
    public boolean alta(Producto pr) {
        if (pr.getCodigo()==null || pr.getCodigo().isEmpty()) {
            mensaje="Debe ingresar un CODIGO";
            return false;
        }
        for (Producto recorrido : DataBase.productos) {
            if (recorrido.getCodigo().equals(pr.getCodigo())) {
                mensaje="Ya existe el producto";
                return false;
            }
        }

        if (pr.getNombre()==null || pr.getNombre().isEmpty()) {
            mensaje="Debe ingresar un NOMBRE";
            return false;
            
        }
        if (pr.getPrecioCompra()<=0) {
            mensaje="El precio de COMPRA no debe ser menor a cero";
            return false;
        }
        if (pr.getPrecioVenta()<pr.getPrecioCompra()) {
            mensaje="El precio de VENTA no puede ser MENOR a COMPRA";
            return false;
        }
        if (pr.getStock()<0) {
            mensaje="El stock no puede ser menor a CERO";
            return false;
        }
        pr.setIdProducto(DataBase.idProducto);
        DataBase.idProducto++;
        DataBase.productos.add(pr);
        mensaje="Productos creado con exito";
        return true;
    }

    @Override
    public boolean baja(int id) {
         for (Producto recorrido : DataBase.productos) {
            if (recorrido.getIdProducto()== id) {
                if (!recorrido.estadoActivo()) {
                    mensaje="Producto ya esta INACTIVO";
                }
                recorrido.setEstado(false);
                mensaje="Producto dado DE BAJA";
            }
            return true;
        }
        
        mensaje = "No se encontró un producto";
        return false;
    }

    @Override
    public boolean modificar(Producto pr) {
        if (pr.getCodigo()==null || pr.getCodigo().isEmpty()) {
            mensaje="Debe ingresar un CODIGO";
            return false;
        }
        for (Producto recorrido : DataBase.productos) {
            if (recorrido.getCodigo().equals(pr.getCodigo())) {
                mensaje="Ya existe el producto";
                return false;
            }
        }
        for (Producto recorrido : DataBase.productos) {
           if (recorrido.getCodigo().equals(pr.getCodigo()) && recorrido.getIdProducto()!= pr.getIdProducto()) {
            mensaje = "Ya existe otro producto con ese codigo";
            return false;
           }
         
        }
        for (Producto recorrido : DataBase.productos) {
        if (recorrido.getIdProducto()== pr.getIdProducto()) {

            recorrido.setNombre(pr.getNombre());
            recorrido.setCodigo(pr.getCodigo());
           
            mensaje = "Producto modificado correctamente.";
            return true;
        }
        }
        mensaje="No se encontro producto para modificar ";
        return false;
     

    }
    
    @Override
    public ArrayList<Producto> listar() {
        return DataBase.productos;
    }

    @Override
    public Producto buscar(String codigo) {
        if (codigo == null || codigo.isEmpty()) {
            mensaje = "Debe ingresar un CÓDIGO";
            return null;
        }

        for (Producto p : DataBase.productos) {
            if (codigo.equalsIgnoreCase(p.getCodigo())) {
                return p;
            }
        }

        mensaje = "Producto no encontrado";
        return null;
    }    
}
