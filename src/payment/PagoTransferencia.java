package payment;

public class PagoTransferencia implements PagoStrategy {

    @Override
    public void procesarPago(double monto) {
        System.out.println("Procesando TRANSFERENCIA bancaria por $" + String.format("%.2f", monto));
    }

    @Override
    public String getTipoPago() {
        return "TRANSFERENCIA";
    }
}
