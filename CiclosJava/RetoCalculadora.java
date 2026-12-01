import java.util.Scanner;

public class RetoCalculadora{
  public static void main(String[] args) {
    
    Scanner consola = new Scanner(System.in);
    
    var salir = false;

    do {
      System.out.println("""
      *** Calculadora Java ***
      1. Suma
      2. Resta
      3. Multiplicacion
      4. Division
      5. Salir
      Selecciona una opcion: 
      """);

      var opcion = consola.nextInt();

      switch (opcion){
      case 1 -> {
        System.out.print("Dame el valor 1: ");
          var valor1 = consola.nextDouble();
        System.out.print("Dame el valor 2: ");
          var valor2 = consola.nextDouble();

          var resultado = valor1 + valor2;

          System.out.printf("El resultado de la suma es: %.2f%n", resultado );
        }
   case 2 -> {
        System.out.print("Dame el valor 1: ");
          var valor1 = consola.nextDouble();
        System.out.print("Dame el valor 2: ");
          var valor2 = consola.nextDouble();

          var resultado = valor1 - valor2;

          System.out.printf("El resultado de la resta es: %.2f%n", resultado );
        }
   case 3 -> {
        System.out.print("Dame el valor 1: ");
          var valor1 = consola.nextDouble();
        System.out.print("Dame el valor 2: ");
          var valor2 = consola.nextDouble();

          var resultado = valor1 * valor2;

          System.out.printf("El resultado de la multiplicacion es: %.2f%n", resultado );
        }
  case 4 -> {
        System.out.print("Dame el valor 1: ");
          var valor1 = consola.nextDouble();
        System.out.print("Dame el valor 2: ");
          var valor2 = consola.nextDouble();

          if (valor2 != 0) {
          
          var resultado = valor1 / valor2;
          
          System.out.printf("El resultado de la division es: %.2f%n", resultado);

          } else {
          System.out.println("No se puede dividir entre 0 papu");    
          }
        }
  case 5 -> { System.out.println("Saliendo del sistema. Hasta pronto!");
          salir = true;
        }
        default -> System.out.println("Opcion invalida seleccione otra opcion");
      }
    } while (!salir);
  }
 }
