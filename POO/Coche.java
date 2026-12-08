public class Coche{
  String modelo;
  String marca;
  int anio;

  void MostrarCoche(){
    System.out.println("Modelo: " + modelo);
    System.out.println("Marca: " + marca);
    System.out.println("Año: " + anio);

  }

  public static void main(String[] args) {
    System.out.println("*** Creacion de clases y obejtos coche ***");
    var objeto1 = new Coche();
    objeto1.modelo = "M4";
    objeto1.marca = "BMW";
    objeto1.anio = 2023;
    objeto1.MostrarCoche();

    System.out.println();

    var objeto2 = new Coche();
    objeto2.modelo = "Escalade";
    objeto2.marca = "Cadilac";
    objeto2.anio = 2025;
    objeto2.MostrarCoche();
  }

}
