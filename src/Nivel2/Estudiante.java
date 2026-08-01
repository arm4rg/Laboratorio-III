package Nivel2;

import java.util.Scanner;

public class Estudiante {
  static Scanner sc = new Scanner(System.in);
  //Atributos
  static private int[] notas = new int[5];

  static void promedio(){
    float sumaNotas=0;
    float promedio;
    for(int i=0; i<notas.length;i++){
      sumaNotas += notas[i];
    }
    promedio = sumaNotas/notas.length;
    System.out.println("El promedio es: " +promedio);
  }


  static void validarNotas(float nota) throws Exception{
      if (nota<0 || nota>100) {
       throw new Exception("La nota ingresada debe estar entre 0 y 100");
      }
    
  }
  public static void main(String[] args){
  float nota=0;
  
  System.out.println( "Bienvenido al Sistema de Notas");  
  System.out.println("Ingrese 5 notas");
  for (int i = 0; i < notas.length; i++) {
        while (true) {
          try {
            System.out.print("Ingrese nota " + (i + 1) + ": ");
            nota = sc.nextFloat();
            validarNotas(nota);
            notas[i] = (int) nota;
            break;
          } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            }
        }
  }

  promedio();
  sc.close();
}

}
