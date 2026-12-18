import java.lang.ref.SoftReference;

public class ClaseAbstracta{
  public static void main(String[] args) {
    FiguraGeometrica figuraGeometrica = new Rectangulo();
    figuraGeometrica.dibujar();
    figuraGeometrica = new Circulo();
    figuraGeometrica.dibujar();
  }
}

abstract class FiguraGeometrica{
  public abstract void dibujar();
}

class Rectangulo extends FiguraGeometrica{
  @Override 
  public void dibujar(){
  System.out.println("Se dubuja un rectangulo");
   }
}

class Circulo extends FiguraGeometrica{
    public void dibujar(){
      System.out.println("Se dibuja un circulo");
  }
}
