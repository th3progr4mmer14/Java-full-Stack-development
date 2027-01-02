package maquina_snacks;
import java.util.List;
import java.util.ArrayList;

public class Snacks {
  private static final List<Snack> snacks = new ArrayList<>();
    static{
      snacks.add(new Snack("Ruffles 128gr", 31));
      snacks.add(new Snack("Coca 600ml", 28));
      snacks.add(new Snack("Vaso con hielos", 15));
  } 
  public static void agregarSnack(Snack snack){
    snacks.add(snack);
  }
  public static void mostrarSnacks(){
    var inventarioSnacks = "";
    for(var snack: snacks){
      inventarioSnacks += snack.toString() + "\n";
    }
    System.out.println("-----Snacks en el inventario-----");
    System.out.println(inventarioSnacks);
  }
  public static List<Snack> getSnacks(){
    return snacks;
  }
}
