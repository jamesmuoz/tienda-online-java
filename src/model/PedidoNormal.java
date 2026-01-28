package model;

public class PedidoNormal implements Pedido {

    @Override
    public void procesarPedido() {
        System.out.println("Procesando pedido NORMAL...");
    }

    @Override
    public String getTipo() {
        return "NORMAL";
    }
}
