public class Arreglos{
  public static void main(String[] args) {
    //Declarar el arreglo 
    int[] numerosEnteros;
    //Inicializar el arreglo (con valores en 0)
    numerosEnteros = new int[5];
    //Declarar e inicializar el arreglo (con valores en 0)
    int[] enteros = new int[6];
    //Declarar e inicializar el arreglo con var
    var numeros = new int[2];

    //Modificar los valores de un arreglo
    enteros[0] = 12;
    enteros[1] = 45;
    enteros[2] = 22;

    //Leer los valores de un arreglo
    System.out.println("Valor 1" + enteros[0]);
    System.out.println("valor 3" + enteros[2]);
    System.out.println("Valor 5" + enteros[4]);

    //Sintaxis simplificada de arreglos
    int[] numeros2 = {123,234,345,456};
    //Utilizando var
    var numero3 = new int[]{123,234,345,456};

    System.out.println("Valor 1 = " + numero3[0]);
    System.out.println("Valor 2 = " + numero3[1]);
    System.out.println("Valor 3 = " + numero3[2]);
    System.out.println("Valor 4 = " + numero3[3]);
  }
}
