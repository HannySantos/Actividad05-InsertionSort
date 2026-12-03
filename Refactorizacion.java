
public class GestorInventario {
    private String nombreArticulo;
    private double precioUnitario;
    private int cantidadStock;

    public String getNombreArticulo() {
        return nombreArticulo;
    }

    public void setNombreArticulo(String nombreArticulo) {
        if (nombreArticulo == null || nombreArticulo.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacio.");
        }
        this.nombreArticulo = nombreArticulo.trim();
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(double precioUnitario) {
        if (precioUnitario < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo.");
        }
        this.precioUnitario = precioUnitario;
    }

    public int getCantidadStock() {
        return cantidadStock;
    }

    public void setCantidadStock(int cantidadStock) {
        if (cantidadStock < 0) {
            throw new IllegalArgumentException("El stock no puede ser negativo.");
        }
        this.cantidadStock = cantidadStock;
    }

    public void actualizarArticulo(String nombreArticulo,
                                   double precioUnitario,
                                   int cantidadStock) {
        setNombreArticulo(nombreArticulo);
        setPrecioUnitario(precioUnitario);
        setCantidadStock(cantidadStock);
    }

    public double calcularTotalConDescuento(double descuento) {
        if (descuento < 0 || descuento > 100) {
            throw new IllegalArgumentException("Descuento fuera de rango.");
        }

        double subtotal = cantidadStock * precioUnitario;
        double totalConDescuento = subtotal - (subtotal * (descuento / 100.0));

        return totalConDescuento;
    }

    public void mostrarResumen(double descuento) {
        double total = calcularTotalConDescuento(descuento);

        System.out.println("Articulo: " + nombreArticulo + " | Stock: " + cantidadStock);
        System.out.println("Total inventario valorizado: $" + total);
    }
    public static void main(String[] args) {
        GestorInventario item = new GestorInventario();

        item.actualizarArticulo("Laptop Pro", 12500.0, 8);

        item.mostrarResumen(10.0);
    }
}
