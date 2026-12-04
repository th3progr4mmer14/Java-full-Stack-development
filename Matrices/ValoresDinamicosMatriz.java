import java.util.Scanner;

public class ValoresDinamicosMatriz{
  public static void main(String[] args) {
    
    Scanner consola = new Scanner(System.in);
    
    System.out.println("*** Introducir valores dinamicos a una matriz ***");

    int renglones, columnas;
      
    System.out.println("Introduce los renglones de la matriz: ");
    renglones = Integer.parseInt(consola.nextLine());

    System.out.println("Introduce las columnas de la matriz: ");
    columnas = Integer.parseInt(consola.nextLine());

    var matriz = new int[renglones][columnas];

    for (var ren = 0; ren < renglones; ren++) {
      for (var col = 0; col < columnas; col++) {
        System.out.println("Valor [" + ren + "][" + col + "] = ");
          matriz[ren][col] = Integer.parseInt(consola.nextLine());

        }
      }
        for (var ren = 0; ren < renglones; ren++) {
          for (var col = 0; col < columnas; col++) {
          System.out.println("matriz[" + ren + "][" + col + "] = " + matriz[ren][col]);
        }
      }
    }
  } 
