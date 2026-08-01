package Nivel1;
import java.util.Scanner;

public class Excepciones {
  static Scanner scanner = new Scanner(System.in);
  public static void main(String[] args) {

    //Inciso 1
    int num1 = 10, num2 = 0;

    System.out.println("Inciso 1");
    try {
      int division = num1/num2;
      System.out.println("Resultado = " +division);
    } catch (java.lang.ArithmeticException e) {
      System.out.println("Ha ocurrido un problema, no se puede dividir entre 0");
    }

    //inciso 2
    float numero;
    System.out.println("Inciso 2");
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
      System.out.println("Por favor ingrese otra cadena de numeros (enteros o decimales) nuevamente...");
    } finally{
      System.out.println("Saliendo del sistema....");
      scanner.nextLine();
    }
    
    //Inciso 6
    float number;
    try {
       System.out.print("Ingrese un numero positivo: ");
      number = scanner.nextFloat();
    //Inciso 7
      validarPositivo(number);
      System.out.println("Numero valido: " +number);
    //Inciso 8
    } catch (IllegalArgumentException e) {
      System.out.println("Ha ocurrido un error, el numero no es positivo, " +e.getMessage());
    }
   

    //Inciso 9
    try {
      System.out.print("Ingrese su edad: ");
      int edad = scanner.nextInt();
      validarEdad(edad);
      System.out.println("Su edad es: " +edad + " anios");
    } catch (IllegalArgumentException e) {
      System.out.println("Error " +e.getMessage());
    }
    

  }

    //Metodo inciso 7
    static void validarPositivo(float numero){
      if (numero < 0){
        throw new IllegalArgumentException(" el numero ingresado es negativo");
      }
    }

    //metodo Inciso 9
    static void validarEdad(int edad){
      if (edad < 0){
        throw new IllegalArgumentException("La edad no puede ser negativa.");
      }
    }

    //Inciso 10
    static void validarPass(String password) throws Exception{
      try {
        if(password.length()<8){
          throw new Exception("La contrasena debe tener al menos 8 caracteres");
        }
      } catch (Exception e) {
        System.out.println("La contrasena es valida, bienvenido");
      }
    }

    static void recibirPass(){
      try {
        System.out.print("Ingrese una contrasena: ");
        String password = scanner.nextLine();
        validarPass(password);
      } catch (Exception e) {
        System.out.println("Error: " +e.getMessage());
      }
        
    }


}
