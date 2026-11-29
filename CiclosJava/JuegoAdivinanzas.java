import java.util.Scanner;
import java.util.Random;

public class JuegoAdivinanzas{
  public static void main(String[] args) {
    
    Scanner consola = new Scanner(System.in);
    Random aleatorio = new Random();

    System.out.println("*** Juego de adivinar el numero con java ***");

    var numeroAleatorio = aleatorio.nextInt(50)+1;
    var numeroIntentos = 0;
    var numeroJugador = 0;
    final var INTENTOS_MAXIMOS = 10;

    while (numeroJugador != numeroAleatorio && numeroIntentos < INTENTOS_MAXIMOS) {
        System.out.print("Ingresa un numero del 1 al 50: ");
      numeroJugador = consola.nextInt();
      numeroIntentos ++;

      if (numeroJugador > numeroAleatorio) {
        System.out.println("El numero secreto es menor papu");
      }else if (numeroJugador < numeroAleatorio){
        System.out.println("El numero secreto es mayor papu");
      }
    }
    if (numeroJugador == numeroAleatorio) {
      System.out.println("felicidades encontraste el numero en " + numeroIntentos + " intentos");
    } else {
      System.out.println("Perdiste papu se te agotaron tus intentos el numero era: " + numeroAleatorio);
    }

  }
}
