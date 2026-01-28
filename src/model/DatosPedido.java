package model;

public class DatosPedido {

    private String nombreCliente;
    private String producto;
    private int cantidad;
    private String direccion;
    private String telefono;
    private String tipoPago;

    public DatosPedido(String nombreCliente, String producto, int cantidad,
            String direccion, String telefono, String tipoPago) {
        this.nombreCliente = nombreCliente;
        this.producto = producto;
        this.cantidad = cantidad;
        this.direccion = direccion;
        this.telefono = telefono;
        this.tipoPago = tipoPago;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public String getProducto() {
        return producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public String getDireccion() {
        return direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getTipoPago() {
        return tipoPago;
    }
}
