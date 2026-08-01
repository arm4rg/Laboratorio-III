package Nivel2;
public class Empleado {
  //Atributos
  private String nombre;
  private float salario;

  //Constructor
  public Empleado(String nombre, float salario){
    this.nombre = nombre;
    this.salario = salario;
  }

  //metodo mostrar datos
  public void mostrarDatos(){
    System.out.println("    Datos del Empleado");
    System.out.println("Nombre: " +nombre);
    System.out.println("Salario: " +salario);
  }
  
  public static void main(String[] args) {
    Empleado empleado1 = new Empleado("Jorge", 2500f);
    empleado1.mostrarDatos();
  }
}
