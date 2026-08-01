package Nivel1;

import java.util.Scanner;

public class Ejercicios17_20 {
    //Inciso 18
    public static int dividir(int a, int b) throws Exception {

        if (b == 0) {
            throw new Exception("No se puede dividir entre cero.");
        }

        return a / b;
    }

    //Inciso 19
    public static void validarNumero(int numero) throws Exception {

        if (numero > 100) {
            throw new Exception("El numero no puede ser mayor que 100.");
        }

        System.out.println("Numero valido.");

    }

    //Inciso 20
    public static void simularError() throws Exception {

        throw new Exception("Error simulado usando throw.");

    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        //Inciso 17
        System.out.println("Inciso 17");

        try {

            System.out.print("Ingrese una palabra: ");
            String palabra = sc.nextLine();

            System.out.print("Ingrese la posicion del caracter: ");
            int posicion = sc.nextInt();

            char letra = palabra.charAt(posicion);

            System.out.println("Caracter: " + letra);

        } catch (StringIndexOutOfBoundsException e) {

            System.out.println("Error: La posición esta fuera del rango de la cadena.");

        }

        //Inciso 18
        System.out.println("\nInciso 18");

        try {

            System.out.print("Ingrese el numerador: ");
            int a = sc.nextInt();

            System.out.print("Ingrese el denominador: ");
            int b = sc.nextInt();

            int resultado = dividir(a, b);

            System.out.println("Resultado = " + resultado);

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());

        }

        //Inciso 19
        System.out.println("\nInciso 19");

        try {

            System.out.print("Ingrese un numero: ");
            int numero = sc.nextInt();

            validarNumero(numero);

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());

        }

        //Inciso 20
        System.out.println("\nInciso 20");

        try {

            simularError();

        } catch (Exception e) {

            System.out.println("Excepcion capturada: " + e.getMessage());

        }

        sc.close();

    }
}
