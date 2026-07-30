import java.util.Scanner;

public class Cuenta {
  //Inciso 6
  private float saldo;

  //Inciso 7
  void depositar(){
    Scanner sc = new Scanner(System.in);
    System.out.println("      DEPOSITAR");
    System.out.print("Monto : Q. " );
    float monto = sc.nextFloat();
    try {
      if (monto <0){
        sc.close();
        throw new IllegalArgumentException("El monto ingresado es negativo, no es valido");
      }
      else{
        saldo += monto;
      }
    } catch (IllegalArgumentException e) {
      System.out.println("Error " + e.getMessage());
    } finally{
      mostrarSaldo();
    }

    
  }

  void mostrarSaldo(){
    System.out.println("      SALDO ACTUAL");
    System.out.println("El saldo es: Q. " +saldo);
  }
  public static void main(String[] args) {
    Cuenta cuenta1 = new Cuenta();
    cuenta1.depositar();
  }
}
