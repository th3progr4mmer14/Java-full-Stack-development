public class Aritmetica{
 
  int operando1;
  int operando2;

    void sumar(){

    var resultado = operando1 + operando2;
    System.out.println("resultado de la suma: " + resultado);
  }

    void restar(){
     var resultado = operando1 - operando2;
    System.out.println("resultado de la resta: " + resultado);
  
    }

  public static void main(String[] args) {
    System.out.println("*** Ejemplo aritmetica ***");
    
    var aritmetica1 = new Aritmetica();
    aritmetica1.operando1 = 5;
    aritmetica1.operando2 = 7;
    aritmetica1.sumar();
 


  }
}
