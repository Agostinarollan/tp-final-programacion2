/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Servicios;
import Repositorio.DataBase;
import Repositorio.IABM;
import Dominio.DetalleVenta;
import Dominio.Venta;
import java.util.ArrayList;
import java.time.LocalDate;
import Dominio.Producto;
import Repositorio.IVentaServicio;

/**
 *
 * @author Agostina
 */
public class VentasServicios implements IVentaServicio<Dominio.Venta>{
     public String mensaje;

    public String getMensaje() {
        return mensaje;
    }

    @Override
    public boolean alta(Venta v) {
         if (v==null) {
            mensaje="VENTA INVALIDA";
            return false;
        }
        if (v.getCliente()==null) {
            mensaje="Debe ingresar un Cliente";
            return false;
        }
        if (v.getFecha() == null) {
            v.setFecha(LocalDate.now());
        }
        if (v.getDetalles()==null || v.getDetalles().isEmpty()) {
            mensaje="Debe ingresar un ITEM";
            return false;
            
        }
        double total = 0;
        for (DetalleVenta reDetalleVenta : v.getDetalles()) {
            if (reDetalleVenta==null) {
                mensaje="Detalle invalido";
                return false;
            }
            if (reDetalleVenta.getProducto()==null) {
                mensaje="Debe seleccionar al menos un item";
                return false;
            }
            if (reDetalleVenta.getCantidad()<=0) {
                 mensaje="Cantidad mayor a CERO";
                return false;
            }
            if (reDetalleVenta.getPrecioVenta()<=0) {
                 mensaje="Precio mayor a CERO";
                return false;
            }
            Producto encontrado= null;
            for (Producto p : DataBase.productos) {
                if (p.getCodigo().equals(reDetalleVenta.getProducto().getCodigo())) {
                    encontrado=p;
                    break;
                }
            }
            if (encontrado==null) {
                mensaje="Producto no encontrado" + reDetalleVenta.getProducto().getCodigo();
                return false;
            }
            if (encontrado.getStock()<reDetalleVenta.getCantidad()) {
                mensaje = "Stock insuficiente para: " + encontrado.getNombre();
                return false;
            }
            reDetalleVenta.calcularSubtotal();
            total +=reDetalleVenta.getSubtotal();
        }
        
        v.setTotal(total);
        
        for (DetalleVenta reDetalleVenta : v.getDetalles()) {
            for (Producto p : DataBase.productos) {
                if (p.getCodigo().equals(reDetalleVenta.getProducto().getCodigo())) {
                    p.setStock(p.getStock() - reDetalleVenta.getCantidad());
                    break;
                    
                }
            }    
        }
        v.setIdVenta(DataBase.idVenta);
        DataBase.idVenta++;
        DataBase.ventas.add(v);
        mensaje = "Venta registrada";
        return true;
    }

    @Override
    public boolean baja(int id) {
        if (id <= 0) {
            mensaje = "Venta no existe";
            return false;
        }

        Venta venta = null;
        for (Venta v : DataBase.ventas) {
            if (v.getIdVenta() == id) {
                venta = v;
                break;
            }
        }

        if (venta == null) {
            mensaje = "No se encontró la venta";
            return false;
        }

        if (venta.getAnulada()) {
            mensaje = "La venta ya está ANULADA";
            return false;
        }

        
        for (DetalleVenta det : venta.getDetalles()) {
            for (Producto p : DataBase.productos) {
                if (p.getCodigo().equals(det.getProducto().getCodigo())) {
                    p.setStock(p.getStock() + det.getCantidad());
                    break;
                }
            }
        }

        venta.setAnulada(true);
        mensaje = "VENTA ANULADA";
        return true;
    }


    @Override
    public ArrayList<Venta> listar() {
        return new ArrayList<>(DataBase.ventas);
    }

    @Override
    public Venta buscar(int id) {
        if (id <= 0) {
                mensaje = "Id de venta inválido";
                return null;
            }

            for (Venta v : DataBase.ventas) {
                if (v.getIdVenta() == id) {
                    mensaje = "Venta encontrada";
                    return v;
                }
            }

            mensaje = "No se encontró la venta";
            return null;    
    }
    
}
