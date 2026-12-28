import java.util.HashMap;
import java.util.Map;

public class Mapa {
  public static void main(String[] args) {
      Map<String,String> persona = new HashMap<>();
    persona.put( "nombre", "Diego");
    persona.put("apellido", "Lopez");
    persona.put("edad", "32");
    persona.put("edad", "32");
    System.out.println("Valores del mapa: ");
    persona.entrySet().forEach(System.out::println);
    persona.put("edad", "42");
    System.out.println("\nNuevos valores");
    persona.entrySet().forEach(System.out::println);
    persona.remove("apellido");
    System.out.println("\nNuevos valores");
    persona.entrySet().forEach(System.out::println);

    //iterar sobre los elementos del mapa por separado
    System.out.println("\nIterando elementos (llave, valor)");
    persona.forEach((llave, valor) -> {
      System.out.println("llave: " + llave + ", valor: " + valor);
    });

    }  
}
