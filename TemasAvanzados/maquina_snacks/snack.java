package maquina_snacks;
import java.util.Objects;

public class Snack {

  @Override
  public int hashCode() {
    return Objects.hash(idSnack, nombre, precio);
  }

  @Override
  public boolean equals(Object obj) {
    if (this == obj) {
      return true;
    }
    if (obj == null) {
      return false;
    }
    if (getClass() != obj.getClass()) {
      return false;
    }
    Snack otro = (Snack) obj;
    return this.idSnack == otro.idSnack && Objects.equals(this.nombre, otro.nombre) && this.precio == otro.precio;
  }

  private static int contadorSnacks;
  private int idSnack;
  private String nombre;
  private double precio;

  public Snack(String nombre, double precio){
    
    this.idSnack = ++contadorSnacks;
    this.nombre = nombre;
    this.precio = precio;
  }
    
    public int getIdSnack(){
      return this.idSnack;
  }

    public String getNombre(){
      return this.nombre;
  }

    public void setNombre(String nombre){
     this.nombre = nombre;
  }

    public double getPrecio(){
      return this.precio;
  }
    
    public void setPrecio(double precio){
      this.precio = precio;
  }

  @Override 
  public String toString(){
    return "id: " + this.idSnack
    + ", Nombre: " + this.nombre
    + ", Precio: " + this.precio;
  }
public static void main(String[] args) {

  }
}
