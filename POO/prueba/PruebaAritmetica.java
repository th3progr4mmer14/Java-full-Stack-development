package prueba;

import aritmetica.Aritmetica;


public class PruebaAritmetica {
    public static void main(String[] args) {
        System.out.println("*** Ejemplo aritmetica ***");
        var aritmetica1 = new Aritmetica(10,13);
        System.out.println("Atributo operando1: " + aritmetica1.getOperando1());
        aritmetica1.setOperando1(12);
        aritmetica1.setOperando2(15);
        aritmetica1.sumar();
        aritmetica1.resta();
      
        System.out.println();
        var aritmetica2 = new Aritmetica(33,45);
        aritmetica2.sumar();
    }
} 
