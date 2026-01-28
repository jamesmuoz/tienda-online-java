package model;

public class PedidoExpress implements Pedido {

    @Override
    public void procesarPedido() {
        System.out.println("Procesando pedido EXPRESS con prioridad...");
    }

    @Override
    public String getTipo() {
        return "EXPRESS";
    }
}
