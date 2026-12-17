package ventas;

public class PruebaVentas {
    public static void main(String[] args) {
        System.out.println("*** Sistema de Venta ***");

        var producto1 = new Producto("Blusa", 30.0);
        var producto2 = new Producto("Cinturon", 20.0);
        var producto3 = new Producto("Zapatos", 50.0);

        var orden1 = new Orden();
        orden1.agregarProducto(producto1);
        orden1.agregarProducto(producto2);
        orden1.mostrarOrden();

        var orden2 = new Orden();
        orden2.agregarProducto(producto3);
        orden2.agregarProducto(producto1);
        orden2.mostrarOrden();

        var orden3 = new Orden();
        orden3.agregarProducto(producto2);
        orden3.agregarProducto(producto3);
        orden3.mostrarOrden();
  }    
}
