/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.actividadtiendaropa;

public class Product {
    public int productId;
    public String name;
    public double price;
    public int stock;
     
    // Método para restar lo vendido del inventario
    void updateStock(int cantidadVendida) {
        stock -= cantidadVendida;
        System.out.println("Stock actualizado de " + name + ": " + stock);
    }
}
