public class Persona {

  //Inciso 1
  private String nombre;
  private int edad;

  //Inciso 2
    //Getter Nombre
  String getNombre(String nombre){
    return nombre;
  }
    //Getter Edad
  int getEdad(int edad){
    return edad;
  }

  //Inciso 3 Constructor basico
  Persona(String nombre, int edad){
    this.nombre = nombre;
    this.edad = edad;
  }

  void mostrarDatos (){
    System.out.println("El nombre es: " +nombre);
    System.out.println("La edad es: " +edad);
  }

  public static void main(String[] args) {
    
  }
}
