package persona;

public class PruebaPersona{


public static void main(String[] args) {
    System.out.println("*** Creacion de clase y objetos persona ***");

    System.out.println("Variable estatica " + Persona.contadorPersonas);
    var objeto1 = new Persona("Eduardo","Suarez");
    objeto1.mostrarPersona();
      
    System.out.println();
    System.out.println(objeto1); 
    System.out.println("Variable dinamica " + Persona.contadorPersonas);
  }
}
