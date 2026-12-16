package persona;

public class Persona{
 static private int contadorPersonas = 0;
  private String nombre;
  private String apellido;
  private int idPersona;

  public Persona(String nombre, String apellido){
    this.nombre = nombre;
    this.apellido = apellido; 
    this.idPersona = ++Persona.contadorPersonas;
  }

  public String getNombre(){
    return this.nombre;
  }

  public void setNombre(String nombre){
    this.nombre = nombre;
  } 

  public String getApellido(){
    return this.apellido;
  }

  public void setApellido(String apellido){
    this.apellido = apellido;
  }
  
  public int getIdPersona(){
    return this.idPersona;
  }

  @Override 
  public String toString(){
    return "id: " + this.idPersona 
    + ", Nombre: " + this.nombre 
    + ", Apellido: " + this.apellido
    + ", Dir de memoria: " + super.toString();

  }

  void mostrarPersona(){
    System.out.println("Nombre: " + this.nombre);
    System.out.println("Apellido: " + this.apellido);
      
  }

  public static int getContadorPersonas(){
    return Persona.contadorPersonas;
  }
}
