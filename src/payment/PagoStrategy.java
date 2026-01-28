package payment;

public interface PagoStrategy {
    void procesarPago(double monto);

    String getTipoPago();
}