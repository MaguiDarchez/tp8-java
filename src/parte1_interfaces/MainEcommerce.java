/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package parte1_interfaces;

/**
 *
 * @author Magui
 */
public class MainEcommerce {
    public static void main(String[] args) {
        Cliente cliente = new Cliente("Magdalena");
        Pedido pedido = new Pedido(cliente);

        pedido.agregarProducto(new Producto("Libro", 2000));
        pedido.agregarProducto(new Producto("Mouse", 3500));

        double total = pedido.calcularTotal();
        System.out.println("Total del pedido: $" + total);

        PagoConDescuento pago = new PagoTarjetaCredito();
        double totalConDescuento = pago.aplicarDescuento(total);
        pago.procesarPago(totalConDescuento);

        pedido.cambiarEstado("Enviado");
    }
}

