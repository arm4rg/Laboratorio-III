package Nivel3.abstraccion;

class Cuadrado extends Figura {
  float lado;

  Cuadrado (float lado){
    this.lado = lado;
  }
  
  @Override
  float area(){
    return lado*lado;
  }
}
