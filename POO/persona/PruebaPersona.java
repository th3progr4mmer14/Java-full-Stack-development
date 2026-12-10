package persona;

public class PruebaPersona{


public static void main(String[] args) {
    System.out.println("*** Creacion de clase y objetos persona ***");
    var objeto1 = new Persona("Eduardo","Suarez");
    objeto1.mostrarPersona();

    System.out.println();

    var objeto2 = new Persona("Angel","Mollinedo");
    objeto2.mostrarPersona();

    objeto2.setNombre("Yoel");
    System.out.println("El nuevo nombre es: " + objeto2.getNombre());
    objeto2.setApellido("Lopez");
    System.out.println("El nuevo apellido es: " + objeto2.getApellido());

  }
}
