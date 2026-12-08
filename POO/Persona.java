public class Persona{
  String nombre;
  String apellido;

  void mostrarPersona(){
    System.out.println("Nombre: " + nombre);
    System.out.println("Apellido: " + apellido);
      
  }

  public static void main(String[] args) {
    System.out.println("*** Creacion de clase y objetos persona ***");
    var objeto1 = new Persona();
    objeto1.nombre = "Eduardo";
    objeto1.apellido = "Suarez";
    objeto1.mostrarPersona();

    System.out.println();

    var obejto2 = new Persona();
    obejto2.nombre = "Angel";
    obejto2.apellido = "Mollinedo";
    obejto2.mostrarPersona();


  }

}
