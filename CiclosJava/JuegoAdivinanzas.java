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

    while (numeroJugador != numeroAleatorio) {
        System.out.print("Ingresa un numero del 1 al 50: ");
      numeroJugador = consola.nextInt();
      numeroIntentos ++;

      if (numeroJugador > numeroAleatorio) {
        System.out.println("El numero secreto es menor papu");
      }else if (numeroJugador < numeroAleatorio){
        System.out.println("El numero secreto es mayor papu");
      }
    }
  System.out.println("Felicidades has encontrado el numero secreto, te ha tomado " + numeroIntentos + " intentos");
  }
}
