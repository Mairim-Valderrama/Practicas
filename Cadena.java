package Practicas;

import java.util.Scanner;

public class Cadena {

	public static void main(String[] args) {

		Scanner obj = new Scanner(System.in);

		System.out.println("Introduzca una cadena");
		String cadena = obj.nextLine();

		char[] arreglo = cadena.toCharArray();

		System.out.println("Imprimiendo caracter por caracter:");

		for(int i=0; i<arreglo.length; i++) {
			System.out.println(arreglo[i]);
		}

		String nuevaCadena = "";

		for(int i=0; i<arreglo.length; i++) {
			nuevaCadena = nuevaCadena + arreglo[i];
		}

		System.out.println("La cadena formada nuevamente es:");
		System.out.println(nuevaCadena);

		System.out.println("Introduzca otra cadena");
		String otraCadena = obj.nextLine();

		String cadenaFinal = nuevaCadena + " " + otraCadena;

		System.out.println("La cadena final es:");
		System.out.println(cadenaFinal);

		obj.close();

	}

}