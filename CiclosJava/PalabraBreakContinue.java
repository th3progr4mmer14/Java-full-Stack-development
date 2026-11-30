public class PalabraBreakContinue{
  public static void main(String[] args) {
    System.out.println("*** Break y continue ***");

    for (var numero = 1;numero < 10; numero++) {
      if (numero %2 == 0){
        System.out.println(numero + " ") {
         break;
      }
  System.out.println("\npalabra continue: ");
      for (var numero = 1; numero < 10; numero++) {
          if(numero %2 == 1){
            continue;
          }
        System.out.println(numero + " ");
      }
    }
  }
}
