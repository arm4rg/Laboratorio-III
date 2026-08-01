package Nivel3;

class Carro implements Vehiculo {
  @Override
  public void arrancar(){
    System.out.println("El carro esta arrancando");
  }

  @Override
  public void frenar(){
    System.out.println("El carro esta frenando");
  }
}
