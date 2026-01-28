package payment;

public class PagoTarjeta implements PagoStrategy {

    @Override
    public void procesarPago(double monto) {
        System.out.println("Procesando pago con TARJETA por $" + String.format("%.2f", monto));
    }

    @Override
    public String getTipoPago() {
        return "TARJETA";
    }
}
