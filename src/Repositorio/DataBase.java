/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Repositorio;

import Dominio.Cliente;
import Dominio.Producto;
import Dominio.Proveedor;
import Dominio.Vendedor;
import Dominio.Venta;
import Dominio.Administrador;
import java.util.ArrayList;

/**
 *
 * @author Agostina
 */
public class DataBase {
    public static  ArrayList<Cliente> clientes=new ArrayList<>();
    public static  ArrayList<Producto> productos=new ArrayList<>();
    public static  ArrayList<Proveedor> proveedores=new ArrayList<>();
    public static  ArrayList<Administrador> administradores=new ArrayList<>();
    public static  ArrayList<Vendedor> vendedores=new ArrayList<>();
    public static  ArrayList<Venta> ventas=new ArrayList<>();
    
    public static int idCliente = 1;
    public static int idProducto = 1;
    public static int idProveedor = 1;
    public static int idAdministrador=1;
    public static int idVendedor = 1;
    public static int idVenta = 1;
}
