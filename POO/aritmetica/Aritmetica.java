package aritmetica;

public class Aritmetica{
 
  private  int operando1;
  private  int operando2;
  
  public Aritmetica(int op1, int op2){
    System.out.println("Ejecutando constructor de Aritmetica");
    operando1 = op1;
    operando2 = op2;
  }  


    void sumar(){

    var resultado = operando1 + operando2;
    System.out.println("resultado de la suma: " + resultado);
  }

    void restar(){
     var resultado = operando1 - operando2;
    System.out.println("resultado de la resta: " + resultado);
  
    }

    public int getOperando1(){
      return this.operando1
  }

    public void getOperando1(int operando1){
      this operando1 = operando1;
  }

  public static void main(String[] args) {
    System.out.println("*** Ejemplo aritmetica ***");
    
    var aritmetica1 = new Aritmetica(55,46);
    //aritmetica1.operando1 = 5;
    //aritmetica1.operando2 = 7;
    aritmetica1.sumar();
    aritmetica1.restar();

    System.out.println();

    var aritmetica2 = new Aritmetica(15, 90);
    //aritmetica2.operando1 = 12;
    //aritmetica2.operando2 = 16;
    aritmetica2.sumar();
    aritmetica2.restar();
    
    
    System.out.println();

    var aritmetica3 = new Aritmetica();
    aritmetica3.operando1 = 22;
    aritmetica3.operando2 = 33;
    aritmetica3.sumar(); 
    aritmetica3.restar();


  }
}
