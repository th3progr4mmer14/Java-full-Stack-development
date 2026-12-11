
public class Animal {
  protected void comer() {
    System.out.println("Como muchas veces durante el dia");
  }

  protected void dormir() {
    System.out.println("Duermo muchas horas");
  }
}

class perro extends Animal {
  public void hacerSonido() {
    System.out.println("Ladrido");
  }
   protected void dormir(){
    System.out.println("Duermo 12 horas al dia");
    System.out.println();
    super.dormir();
  }

}

class pruebaAnimal {
  public static void main(String[] args) {
    System.out.println("*** Ejemplo de herencia en java ***");
    System.out.println("Clase padre animal");
    var animal1 = new Animal();
    animal1.comer();
    animal1.dormir();

    System.out.println();

    System.out.println("Clase hijo Soy un perro");
    var perro1 = new perro();
    perro1.hacerSonido();
    perro1.comer();
    perro1.dormir();


  }
}
