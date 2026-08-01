package Nivel2;
import java.util.Scanner;

public class Producto {

  static Scanner sc = new Scanner(System.in);
  //Atributos
  private String nombreProducto;
  private float precio;

  Producto(){

  }
  //Constructor
  Producto(String nombreProducto, float precio){
    this.nombreProducto = nombreProducto;
    this.precio = precio;
  }

  void mostrarProducto(){
    System.out.println("  *Producto: " +nombreProducto);
    System.out.println("    --Precio: Q. " +precio);
  }

  public static void main(String[] args) {
    //inciso 15 Creando lista de productos
    Producto[] productos = new Producto[5];

    for (int i = 0; i < productos.length; i++) {
    productos[i] = new Producto();   // Crear el objeto para cada uno de los productos
    }


    //Ciclo para llenar el nombre y precio de cada producto
      for(int i = 0; i<productos.length; i++){
        System.out.print("Nombre del producto: " );
        productos[i].nombreProducto = sc.nextLine();
        System.out.print("Precio: Q.");
        productos[i].precio = sc.nextFloat();
        sc.nextLine();//Limpiando el buffer
      }

    //Ciclo para mostrar nombre y precio de cada producto
      for(int i = 0; i<productos.length; i++){
      productos[i].mostrarProducto();
     }
      
     sc.close();
  }

}
