import java.util.TreeSet;
import java.util.Set;

public class Sets{
  public static void main(String[] args) {
    Set<String> conjunto = new TreeSet<>();
    conjunto.add("Eduardo");
    conjunto.add("Carlos");
    conjunto.add("Victoria");
    
    System.out.println("Elementos del set");
    conjunto.forEach(System.out::println);

    conjunto.remove("Carlos");
    System.out.println("\nNuevos elementos del set");
    conjunto.forEach(System.out::println);
  }
}
