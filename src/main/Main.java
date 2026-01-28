package main;

import payment.PagoStrategy;
import payment.PagoTarjeta;
import payment.PagoEfectivo;
import payment.PagoTransferencia;

import factory.PedidoFactory;
import model.Pedido;
import model.DatosPedido;
import observer.ClienteObservador;
import observer.PedidoObservable;

import java.util.Scanner;
import java.util.Random;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.println(" Bienvenido a la Tienda Online: TODO EN UNO  ");

        // Datos del cliente
        System.out.print("Ingrese su nombre: ");
        String nombreCliente = scanner.nextLine();

        System.out.print("Ingrese su teléfono: ");
        String telefono = scanner.nextLine();

        System.out.print("Ingrese su dirección: ");
        String direccion = scanner.nextLine();

        // Datos del producto
        System.out.print("Ingrese el producto que desea comprar: ");
        String producto = scanner.nextLine();

        System.out.print("Ingrese la cantidad: ");
        int cantidad = scanner.nextInt();

        // tipo de pedido
        System.out.println("\nSeleccione el tipo de pedido:");
        System.out.println("1. NORMAL");
        System.out.println("2. EXPRESS");
        System.out.print("");
        System.out.print("Opción: ");
        int opcionPedido = scanner.nextInt();

        String tipoPedido;
        if (opcionPedido == 1) {
            tipoPedido = "NORMAL";
        } else {
            tipoPedido = "EXPRESS";
        }

        // tipo de pago
        System.out.println("\nSeleccione el tipo de pago:");
        System.out.println("1. TARJETA");
        System.out.println("2. EFECTIVO");
        System.out.println("3. TRANSFERENCIA");
        System.out.print("");
        System.out.print("Opción: ");
        int opcionPago = scanner.nextInt();
        scanner.nextLine(); // limpiar buffer

        PagoStrategy pagoStrategy;

        if (opcionPago == 1) {
            pagoStrategy = new PagoTarjeta();
        } else if (opcionPago == 2) {
            pagoStrategy = new PagoEfectivo();
        } else {
            pagoStrategy = new PagoTransferencia();
        }

        // Precio aleatorio del producto
        double precioUnitario = 10000 + (50000 - 10000) * random.nextDouble();
        double total = precioUnitario * cantidad;

        // Crear datos del pedido
        DatosPedido datosPedido = new DatosPedido(
                nombreCliente,
                producto,
                cantidad,
                direccion,
                telefono,
                pagoStrategy.getTipoPago());

        // Crear pedido usando Factory Method
        Pedido pedido = PedidoFactory.crearPedido(tipoPedido);

        // Observer
        PedidoObservable pedidoObservable = new PedidoObservable();
        ClienteObservador cliente = new ClienteObservador(nombreCliente);
        pedidoObservable.agregarObservador(cliente);

        // Flujo del pedido
        pedidoObservable.notificarObservadores("Pedido creado");
        System.out.print("");

        pedidoObservable.notificarObservadores("Pedido procesado");

        pedidoObservable.notificarObservadores("Pedido enviado a la dirección indicada");

        pedidoObservable.notificarObservadores("Pedido finalizado");
        pagoStrategy.procesarPago(total);

        // Resumen final
        System.out.println("\n=== RESUMEN DEL PEDIDO ===");
        System.out.println("Cliente: " + datosPedido.getNombreCliente());
        System.out.println("Teléfono: " + datosPedido.getTelefono());
        System.out.println("Dirección: " + datosPedido.getDireccion());
        System.out.println("Producto: " + datosPedido.getProducto());
        System.out.println("Cantidad: " + datosPedido.getCantidad());
        System.out.println("Precio unitario: $" + String.format("%.2f", precioUnitario));
        System.out.println("Total a pagar: $" + String.format("%.2f", total));
        System.out.println("Tipo de pedido: " + pedido.getTipo());
        System.out.println("Tipo de pago: " + datosPedido.getTipoPago());
        System.out.println("Estado final: FINALIZADO");

        scanner.close();
    }
}
