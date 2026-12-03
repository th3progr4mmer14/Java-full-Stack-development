public class Matrices{
  public static void main(String[] args) {
    System.out.println("*** Matrices java ***");
      
    //Como inicializar una matriz con tipo especifico
    int[] matriz = new int[2][3];

    //Ahora utilizando var
    var matriz1 = new int[2][3];
    
    // Modificar valores de la matriz
    matriz[0][0] = 100;
    matriz[0][1] = 200;
    matriz[0][2] = 300;
    matriz[1][0] = 400;
    matriz[1][1] = 500;
    matriz[1][2] = 600;

    // Acceder a los valores
    System.out.println("Valoe 1 [0][0] = " + matriz[0][0]);
  
  }
}
