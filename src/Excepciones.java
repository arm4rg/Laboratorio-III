import java.util.Scanner;

public class Excepciones {
  static Scanner scanner = new Scanner(System.in);
  public static void main(String[] args) {
    System.out.print("Ingrese el numero que desea dividir: ");
    float dividendo = scanner.nextFloat();
    System.out.print("El numero ingresado es "+dividendo);
    scanner.close();
  }
}
