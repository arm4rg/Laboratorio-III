package Nivel1;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Ejercicios21_25 {
  static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {

        int opcion = 0;

        do {
            try {
                System.out.println("\n===== MENU =====");
                System.out.println("1. Validar email");
                System.out.println("2. Validar longitud de texto");
                System.out.println("3. Controlar error de entrada");
                System.out.println("4. Reintentar lectura");
                System.out.println("5. Salir");
                System.out.print("Seleccione una opcion: ");

                opcion = sc.nextInt();
                sc.nextLine(); // para limpiar el buffer
                switch (opcion) {
                    case 1:
                        validarEmail();
                        break;
                    case 2:
                        validarTexto();
                        break;
                    case 3:
                        controlarEntrada();
                        break;
                    case 4:
                        reintentarLectura();
                        break;
                    case 5:
                        System.out.println("Programa finalizado");
                        break;
                    default:
                        System.out.println("Opcion no valida");
                }


            } catch (InputMismatchException e) {        //Evita que el sistema colapse al meter letras en lugar de numeros
                System.out.println("Error: Debe ingresar un numero.");
                sc.nextLine();
            }

        } while (opcion != 5);


    }

    //Inciso 21
    public static void validarEmail() {

        System.out.print("Ingrese email: ");
        String email = sc.nextLine();


        if(email.matches("[a-zA-Z0-9]+@[a-zA-Z]+\\.com")) {   //Es como una expresion regular que valida que tenga letras y numeros
            System.out.println("Email valido");                   //seguido de una @ luego solo letras (mayusculas o minusculas)
        }                                                           //seguido de un .com obligatorio
        else {
            System.out.println("Email incorrecto");
        }

    }

    //Inciso 22
    public static void validarTexto() {
        try {
            System.out.print("Ingrese texto (de minimo 5 caracteres): ");
            String texto = sc.nextLine();

            if(texto.length() < 5) {
                throw new Exception("El texto debe tener minimo 5 caracteres");
            }

            System.out.println("Texto valido");

        } catch(Exception e) {      //Forma generica de capturar cualquier error
            System.out.println("Error: " + e.getMessage());

        }

    }

    //Inciso 23
    public static void controlarEntrada() {
        try {
            System.out.print("Ingrese una edad: ");
            int edad = sc.nextInt();

            if(edad < 0) {

                throw new Exception("La edad no puede ser negativa");

            }

            System.out.println("Edad ingresada: " + edad);


        } catch(InputMismatchException e) {   //Si meto una o mas letras en lugar de numeros

            System.out.println("Error: Debe escribir un numero entero");
            sc.nextLine();


        } catch(Exception e) {    //Captura cualquier error que suceda

            System.out.println("Error: " + e.getMessage());

        }


    }

    // 24. Reintentar lectura si ocurre error
    public static void reintentarLectura() {
        boolean correcto = false;
        while(!correcto) {
            try {

                System.out.print("Ingrese un numero: ");

                int numero = sc.nextInt();

                System.out.println("Numero ingresado: " + numero);

                correcto = true;


            } catch(InputMismatchException e) {

                System.out.println("Error, intente nuevamente");

                sc.nextLine();

            }


        }
}
}
