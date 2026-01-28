package payment;

public class PagoEfectivo implements PagoStrategy {

    @Override
    public void procesarPago(double monto) {
        System.out.println("Pago en EFECTIVO por $" + String.format("%.2f", monto));
    }

    @Override
    public String getTipoPago() {
        return "EFECTIVO";
    }
}
