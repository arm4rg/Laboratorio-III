package Nivel3.abstraccion;
class Circulo extends Figura {
  //Atributo
  float radio;

  Circulo (float radio){
    this.radio = radio;
  }

  @Override
  float area(){
    return 3.14159f*radio*radio;
  }
}
