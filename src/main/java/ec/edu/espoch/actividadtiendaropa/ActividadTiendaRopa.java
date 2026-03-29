/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package ec.edu.espoch.actividadtiendaropa;
import java.util.Scanner;


public class ActividadTiendaRopa {

    public static void main(String[] args) {
  
        Scanner tienda = new Scanner(System.in);
        // REGISTRO DEL CLIENTE
        Customer cliente = new Customer();
        System.out.println("REGISTRO DE CLIENTE");
        System.out.print("Ingrese ID del cliente: ");
        cliente.customerId = tienda.nextInt();
        tienda.nextLine(); 

        System.out.print("Ingrese nombre completo: ");
        cliente.name = tienda.nextLine();

        System.out.print("Ingrese correo: ");
        cliente.email = tienda.nextLine();

        // CONFIGURACIÓN DEL CATÁLOGO (Ya están registrados)
        // Opción 1
        Product product1 = new Product();
        product1.productId = 201;
        product1.name = "Camiseta Oversize";
        product1.price = 24.99;
        product1.stock = 50;

        // Opción 2
        Product product2 = new Product();
        product2.productId = 202;
        product2.name = "Jean Baggy";
        product2.price = 50.50;
        product2.stock = 50;

        // Opción 3
        Product product3 = new Product();
        product3.productId = 203;
        product3.name = "Gorra Urbana";
        product3.price = 20.00;
        product3.stock = 50;

        // MENÚ DE SELECCIÓN DE PRENDA
        System.out.println("ELIJA UNA PRENDA DE ZONA 90");
        System.out.println("1. " + product1.name + " : " + product1.price );
        System.out.println("2. " + product2.name + " : " + product2.price );
        System.out.println("3. " + product3.name + " : " + product3.price );
        System.out.print("Seleccione el número 1, 2 o 3: ");
        int opcion = tienda.nextInt();

        // Lógica para saber qué producto eligió
        Product elegido;
        if (opcion == 1) {
            elegido = product1;
        } else if (opcion == 2) {
            elegido = product2;
        } else {
            elegido = product3;
        }

        // 4. CANTIDAD Y CÁLCULO
        SaleDetail detalle = new SaleDetail();
        System.out.print("¿Cuántas unidades de '" + elegido.name + "' lleva?: ");
        detalle.quantity = tienda.nextInt();

        double subtotalCalculado = detalle.calculateSubtotal(elegido.price);

        // GENERAR VENTA Y MOSTRAR FACTURA
        Sale ventaActual = new Sale();
        ventaActual.saleId = 206;
        ventaActual.date = "29/03/2026";
        ventaActual.total = subtotalCalculado;

        System.out.println("....................................");
        System.out.println("          FACTURA ZONA 90           ");
        System.out.println("....................................");
        cliente.displayCustomer();
        System.out.println("....................................");
        System.out.println("Producto: " + elegido.name);
        System.out.println("Precio Unitario: " + elegido.price);
        System.out.println("Cantidad: " + detalle.quantity);
        System.out.println("Subtotal: $" + subtotalCalculado);
        System.out.println("....................................");
        ventaActual.displaySale();
        
        // 6. ACTUALIZAR STOCK USANDO TU MÉTODO
        System.out.println("ESTADO DEL INVENTARIO");
        elegido.updateStock(detalle.quantity);
        System.out.println("....................................");

        tienda.close();
    }
 }

