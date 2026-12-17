package ventas;

public class Orden {
    private static int contadorOrdenes = 0;
    private static final int MAX_PRODUCTOS = 10;

    private int idOrden;
    private Producto[] productos;
    private int contadorProductos = 0;   // cuántos productos lleva ESTA orden

    public Orden() {
        this.idOrden = ++Orden.contadorOrdenes;
        this.productos = new Producto[MAX_PRODUCTOS];
    }

    public void agregarProducto(Producto producto) {
        if (this.contadorProductos < MAX_PRODUCTOS) {
            this.productos[this.contadorProductos++] = producto;
        } else {
            System.out.println("Se ha superado el maximo de productos: " + MAX_PRODUCTOS);
        }
    }

    public double calcularTotal() {
        double total = 0;
        for (int i = 0; i < this.contadorProductos; i++) {
            total += this.productos[i].getPrecio();
        }
        return total;
    }

    public void mostrarOrden() {
        System.out.println("Id Orden: " + this.idOrden);
        System.out.println("\tTotal de la Orden: $" + this.calcularTotal());
        System.out.println("\tProductos de la Orden:");
        for (int i = 0; i < this.contadorProductos; i++) {
            System.out.println("\t\t" + this.productos[i]);
        }
    }
}
