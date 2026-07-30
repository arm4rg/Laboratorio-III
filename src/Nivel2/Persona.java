package Nivel2;
public class Persona {

  //Inciso 1
  private String nombre;
  private int edad;

  //Inciso 2
    //Getter Nombre
  String getNombre(){
    return this.nombre;
  }

    //Setter Nombre
  void setNombre(String nombre){
      this.nombre = nombre;
    }
    //Getter Edad
  int getEdad(){
    return this.edad;
  }

    //Setter Edad
  void setEdad(int edad){
    this.edad = edad;
  }

  //Inciso 3 Constructor basico
  Persona(String nombre, int edad){
    this.nombre = nombre;
    this.edad = edad;
  }

  //Metodo para mostrar datos recibe los objetos como parametros desde la funcion main y los nombra como p (de persona)
  public static void mostrarDatos (Persona p){
    System.out.println("El nombre es: " +p.getNombre());
    System.out.println("La edad es: " +p.getEdad() +" anios");
  }

  public static void main(String[] args) {
    Persona persona1 = new Persona("Juan Carlos", 39);
    //Mostrando los datos de la persona 1 usando el metodo mostrar datos, funciona enviandole el objeto como argumento al metodo
    mostrarDatos(persona1);

    //Modificando nombre y edad de persona 1
    persona1.setNombre("Joan Perez");
    persona1.setEdad(55);

    System.out.println("    Mostrando nuevos datos de nombre y edad modificados");
    mostrarDatos(persona1);
       
  }
}
