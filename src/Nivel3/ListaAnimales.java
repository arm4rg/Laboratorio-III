package Nivel3;

import java.util.ArrayList;

public class ListaAnimales {
  public static void main(String[] args) {
    //Creando una lista de animales
    ArrayList<Animal> animales = new ArrayList<>();

    //Agregando animales a la lista
    animales.add(new Animal());
    animales.add(new Perro());
    animales.add(new Gato());

    System.out.println("***Recorriendo lista de animales***");
    //Recorrer la lista de animales
    for (Animal animal : animales) {
      animal.hacerSonido();
    }

    System.out.println("***Ejecutando el mismo metodo para distintos objetos***");
    //Ejecutar el mismo metodo para diferentes objetos de tipo animal
    Animal animal1 = new Perro();
    Animal animal2 = new Gato();

    animal1.hacerSonido();
    animal2.hacerSonido();

  }
}
