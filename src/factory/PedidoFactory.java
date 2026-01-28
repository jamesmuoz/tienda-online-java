package factory;

import model.Pedido;
import model.PedidoNormal;
import model.PedidoExpress;

public class PedidoFactory {

    public static Pedido crearPedido(String tipo) {
        if (tipo.equalsIgnoreCase("NORMAL")) {
            return new PedidoNormal();
        } else if (tipo.equalsIgnoreCase("EXPRESS")) {
            return new PedidoExpress();
        } else {
            throw new IllegalArgumentException("Tipo de pedido no válido");
        }
    }
}
