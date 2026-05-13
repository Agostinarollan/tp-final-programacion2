/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Repositorio;

import java.util.ArrayList;

/**
 *
 * @author Agostina
 */
public interface IABM<T> {
    boolean alta(T obj);
    boolean baja(int id);
    boolean modificar(T obj);
    ArrayList<T> listar();
    T buscar(String b);
    
}
