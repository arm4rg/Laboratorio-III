package Nivel3;

class Moto implements Vehiculo {
  @Override
  public void arrancar(){
    System.out.println("La moto esta arrancando");
  }

  @Override
  public void frenar(){
    System.out.println("La moto esta frenando");
  }
}
