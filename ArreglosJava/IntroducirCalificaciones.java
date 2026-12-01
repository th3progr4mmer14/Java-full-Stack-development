import java.util.Scanner;

public class IntroducirCalificaciones {
    public static void main(String[] args) {
        // Introducir valores a un arreglo
        var consola = new Scanner(System.in);
         System.out.println("*** Promedio de calificaciones ***");
        // Declarar el arreglo
        System.out.print("Cuantas calificaciones quieres agregar? ");
        var totalcalificaciones = Integer.parseInt(consola.nextLine());
        // Creamos de manera dinámica el arreglo
        var calificaciones = new int[totalcalificaciones];

        var acumulador = 0;

        // Solicitar los valores del arreglo
        for(var i=0; i < totalcalificaciones; i++){
            System.out.print("Calificaciones[" + i + "] = ");
            calificaciones[i] = Integer.parseInt(consola.nextLine());
            acumulador = acumulador + calificaciones[i];
            
        }
        // Imprimir los valores del arreglo
        var promedio = acumulador / totalcalificaciones;
        System.out.println("\nPromedio de las calificaciones: " + promedio);
    }
}

