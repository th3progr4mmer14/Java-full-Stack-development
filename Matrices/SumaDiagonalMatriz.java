import java.util.Scanner;

public class SumaDiagonalMatriz{
  public static void main(String[] args) {
    
    Scanner consola = new Scanner(System.in);
    int renglones, columnas;
      
    System.out.println("Proporciona los renglones de la matriz: ");
    renglones = Integer.parseInt(consola.nextLine());
 
    System.out.println("Proporciona las columnas de la matriz: ");
    columnas = Integer.parseInt(consola.nextLine());

    var matriz = new int[renglones][columnas];

    for (var ren = 0; ren < renglones; ren++) {
      for (var col = 0; col < columnas; col++) {
        System.out.println("Valor [" + ren + "][" + col + "] = ");
          matriz[ren][col] = Integer.parseInt(consola.nextLine());

        }
      }
      System.out.println();
      var sumaDiagonal = 0;
      for (var ren = 0; ren < renglones; ren++) {
        for (var col = 0; col < columnas; col ++) {
          if (ren == col) {
            sumaDiagonal += matriz[ren][col];

          }
        }
      } 
        System.out.println("suma Diagonal de la matriz: " + sumaDiagonal);
  }
}
