package ventas;


public class Producto{
 
  private final int idProducto;
  private String nombreProducto;
  private double precioProducto;
  private static int contadorProductos;

  public Producto(String nombreProducto, double precioProducto){
    this.idProducto = ++Producto.contadorProductos;
    this.nombreProducto = nombre;
    this.precioProducto = precio;
  }
   public int getIdProducto(){
    return this.idProducto;
  }  
    public String getNombreProducto{
      return this.nombreProducto;
  }
    public void setNombreProducto{
      this.nombreProducto = nombreProducto;
  }  

}
