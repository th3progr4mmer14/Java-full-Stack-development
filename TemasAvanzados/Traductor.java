public interface Traductor{
  
  void Traducir();
    default void IniciarTraductor(){
      System.out.println("Iniciando traductor...");
  }
}

  class Ingles implements Traductor{
  @Override   
  public void Traducir(){
      System.out.println("Tradusco a ingles");
  }
}
  class Frances implements Traductor{
  public void Traducir(){
      System.out.println("Traduciendo a frances..");
  }
}

class PruebaTraductor{
  public static void main(String[] args) {
    Traductor ingles =  new Ingles();
    ingles.Traducir();
    ingles.IniciarTraductor();

    Traductor frances = new Frances();
    frances.Traducir();
    frances.IniciarTraductor();
  }
}
