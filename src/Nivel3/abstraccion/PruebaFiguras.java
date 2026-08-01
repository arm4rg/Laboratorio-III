package Nivel3.abstraccion;

import java.util.ArrayList;

public class PruebaFiguras {
  public static void main(String[] args) {
    //Creando la lista de figuras (reservamos el espacio en la memoria)
    ArrayList<Figura> figuras = new ArrayList<>();

    //Agregando figuras a la lista
    figuras.add(new Cuadrado(5));   //Figura de tipo cuadrado con longitud de lado de 5 unidades
    figuras.add(new Circulo(7));
    figuras.add(new Cuadrado(10));
    figuras.add(new Circulo(8));
    
    //Hacer el calculo del area de las figuras cuadrado y circulo usando el metodo area() -->Aplique el polimorfismo acá
    for(Figura fig : figuras){
      System.out.println("El area del " +fig.getClass().getSimpleName() +" es de "+fig.area() +" unidades cuadradas.");
    }

  }
}
