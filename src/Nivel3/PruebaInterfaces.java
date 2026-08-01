package Nivel3;

public class PruebaInterfaces {
  public static void main(String[] args) {
    //Creando vehiculo de tipo carro
    Vehiculo vehiculo1 = new Carro();
    //Creando vehiculo de tipo moto
    Vehiculo vehiculo2 = new Moto();
    System.out.println("***Uso de Interfaces****");
    //Usando polimorfismo para usar metodos 
    vehiculo1.arrancar();
    vehiculo1.frenar();
    vehiculo2.arrancar();
    vehiculo2.frenar();
  }
}
