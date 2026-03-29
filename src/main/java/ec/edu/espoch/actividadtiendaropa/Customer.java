/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.actividadtiendaropa;

public class Customer {
    public int customerId;
    public String name;
    public String email;

    void displayCustomer() {
        System.out.println("Cliente: " + name + " (ID: " + customerId + ")");
        System.out.println("Email: " + email);
    }
}
