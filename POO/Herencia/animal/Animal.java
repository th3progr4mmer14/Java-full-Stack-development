
public class Animal {

  protected void hacerSonido(){
    System.out.println("El animal hace un sonido");
  }
}

class perro extends Animal {
  @Override 
  protected void hacerSonido() {
    System.out.println("El pero hace wuauf");
  }
}

class gato extends Animal{
  @Override 
  protected void hacerSonido(){
  System.out.println("El gato hace miau");
  }  
}


class pruebaAnimal {
  
  //Metodo polimorfico
  static void imprimirSonido(Animal animal){
      animal.hacerSonido();
  }
  public static void main(String[] args) {
    
    //var animal1 = new Animal();
    //var animal1 = new perro();
    var animal1 =  new gato();
      imprimirSonido(animal1);
  }
} 
