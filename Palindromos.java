package Practicas;

import java.util.Scanner;

public class Palindromos {

	public static void main(String[] args) {

		Scanner obj = new Scanner(System.in);

		System.out.println("Introduzca una cadena");
		String cadena = obj.nextLine();

		// Limpiar la cadena
		cadena = cadena.toLowerCase().replaceAll("\\s+", "");

		String cadenaInvertida = "";

		for(int i = cadena.length() - 1; i >= 0; i--) {
			cadenaInvertida = cadenaInvertida + cadena.charAt(i);
		}

		if(cadena.equals(cadenaInvertida)) {
			System.out.println("Es un palindromo");
		}
		else {
			System.out.println("No es un palindromo");
		}

		obj.close();
	}
}