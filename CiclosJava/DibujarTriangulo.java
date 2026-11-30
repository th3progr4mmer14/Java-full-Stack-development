import java.util.Scanner;

public class DibujarTriangulo{
  public static void main(String[] args) {
    
    Scanner consola = new Scanner(System.in);

    System.out.println("*** Dibuja un triangulo ***");

    System.out.println("Proporciona el numero de filas: ");
    var numeroFilas = consola.nextInt();

  for (var fila = 1; fila <= numeroFilas; fila++) {
      var espaciosBlanco = " ".repeat(numeroFilas - fila);
      var asteriscos = "*".repeat(2 * fila - 1);
      System.out.println(espaciosBlanco + asteriscos);
    }
  }
}
