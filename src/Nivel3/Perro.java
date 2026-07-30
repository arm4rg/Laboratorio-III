package Nivel3;

public class Perro extends Animal{
  //Sobreescritura de metodo sonido

  @Override
  protected void hacerSonido(){
    System.out.println("El perro hace guau, guau");
  }


  public static void main(String[] args) {
    Perro perro1 = new Perro();
    System.out.println("    ***Clase Perro derivada de Clase Animal***");
    perro1.hacerSonido();
  }
}
