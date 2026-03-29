/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.actividadtiendaropa;

public class Sale {
    public int saleId;
    public String date;
    public double total;

    void displaySale() {
        System.out.println("Venta #" + saleId + " | Fecha: " + date);
        System.out.println("Total a pagar: $" + total);
    }
}
