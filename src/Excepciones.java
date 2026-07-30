import java.util.Scanner;

public class Excepciones {
  static Scanner scanner = new Scanner(System.in);
  public static void main(String[] args) {

    //Inciso 1
    int num1 = 10, num2 = 0;
    try {
      int division = num1/num2;
      System.out.println("Resultado = " +division);
    } catch (java.lang.ArithmeticException e) {
      System.out.println("Ha ocurrido un problema, no se puede dividir entre 0");
    }

    float numero;
    System.out.print("Ingrese un numero: ");
    try {
      numero = scanner.nextFloat();
      System.out.println("El numero ingresado es: " +numero);
    } catch (java.util.InputMismatchException e) {
      System.out.println("Ha ocurrido un error, ha ingresado una letra en lugar de un numero, ingrese uno nuevamente.");
    }finally{
      scanner.nextLine();     //Para limpiar el buffer 
    }

    //Inciso 3,4 y 5
    String cadenaDeNumeros;
    System.out.print("Ingrese una cadena de numeros: ");
    try {
      cadenaDeNumeros = scanner.next();
      System.out.println("La cadena de numeros convertida es: " +Double.parseDouble(cadenaDeNumeros) );
    } catch (java.lang.NumberFormatException e) {
      System.out.println("A ingresado caracteres invalidos a la cadena de numeros.");
      System.out.println("El error especifico es: " +e.getMessage());   //Para mostrar mensaje personalizado 
    } finally{
      System.out.println("Por favor ingrese otra cadena de numeros (enteros o decimales) nuevamente...");
    }
    
    //Inciso 
    
   
  }
}
