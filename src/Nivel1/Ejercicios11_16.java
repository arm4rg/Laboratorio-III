package Nivel1;

import java.util.Scanner;

public class Ejercicios11_16 {
    //Inciso 13
    public static void validarNumero(int numero) throws Exception {
        if (numero < 0) {
            throw new Exception("El numero no puede ser negativo.");
        }
        System.out.println("Número válido.");
    }

    //Inciso 15
    public static void validarNombre(String nombre) throws ExcepcionPersonalizada {

        if (nombre.equalsIgnoreCase("admin")) {
            throw new ExcepcionPersonalizada("El nombre 'admin' no está permitido.");
        }
        System.out.println("Nombre aceptado.");
    }

    //Inciso 16
    public static void validarTexto(String texto) throws Exception {
        if (texto.isEmpty()) {
            throw new Exception("El texto no puede estar vacio.");
        }
        System.out.println("El texto ingresado es valido.");
    }

    public static void main(String[] args) {
      //Creando objeto escanner para ingresar datos por consola
        Scanner sc = new Scanner(System.in);

        //Inciso 11
        System.out.println("Inciso 11");

        int[] numeros = {10,20,30,40,50};

        try {

            System.out.print("Ingrese un indice del 0 al 4: ");
            int indice = sc.nextInt();

            System.out.println("Valor = " + numeros[indice]);

        } catch (ArrayIndexOutOfBoundsException e) {    //Error indice fuera de rango de los arreglos

            System.out.println("Error: Indice fuera del rango del arreglo.");

        }

        //Inciso 12
        System.out.println("\nInciso 12");

        try {

            System.out.print("Ingrese un numero: ");
            int a = sc.nextInt();

            System.out.print("Ingrese otro numero: ");
            int b = sc.nextInt();

            int resultado = a / b;

            System.out.println("Resultado = " + resultado);

        } catch (ArithmeticException e) {

            System.out.println("Error: Division entre cero.");

        } catch (java.util.InputMismatchException e) {

            System.out.println("Error: Debe ingresar unicamente numeros.");

        }

        sc.nextLine();

        //Inciso 13
        System.out.println("\nInciso 13");

        try {

            System.out.print("Ingrese un numero positivo: ");
            int numero = sc.nextInt();

            validarNumero(numero);

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());

        }

        sc.nextLine();

        //inciso 14 y 15
        System.out.println("\nInciso 14 y 15");

        try {

            System.out.print("Ingrese un nombre: ");
            String nombre = sc.nextLine();

            validarNombre(nombre);

        } catch (ExcepcionPersonalizada e) {

            System.out.println("Excepcion personalizada: " + e.getMessage());

        }

        //Inciso 16
        System.out.println("\nInciso 16");

        try {

            System.out.print("Ingrese un texto: ");
            String texto = sc.nextLine();

            validarTexto(texto);

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());

        }

        sc.close();

}
}
