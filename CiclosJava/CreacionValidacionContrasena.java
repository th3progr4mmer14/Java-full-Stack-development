import java.util.Scanner;

public class CreacionValidacionContrasena{
  public static void main(String[] args) {
    Scanner consola = new Scanner(System.in);

    System.out.println("*** Sistema de creacion y validacion de contraseña ***");

    var contrasena = " ";
    
    do {
      System.out.println("Crea una contraseña con al menos 6 caracteres");
      contrasena = consola.nextLine();


      if (contrasena.length() < 6) {
        System.out.println("Contraseña invalida. La contraseña debe de ser de al menos 6 caracteres");

      }
    } while (contrasena.length() < 6);
    System.out.println("Contraseña valida");
  }
}
