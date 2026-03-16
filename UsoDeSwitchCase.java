package Practicas;
import java.util.Scanner;

public class UsoDeSwitchCase {

	public static void main(String[] args) {

		Scanner obj = new Scanner(System.in);
		int x;

		System.out.println("Elija una opcion de menu");
		System.out.println("1. Imprime un mensaje");
		System.out.println("2. Hacer una suma");
		System.out.println("3. Llamar al metodo maullar");
		System.out.println("4. Leer desde teclado un mensaje");
		System.out.println("5. Salir");

		x = obj.nextInt();

		switch(x) {

		case 1:
			System.out.println("Me encanta la programacion!");
			break;

		case 2:
			System.out.println("Introduzca el primer numero a sumar");
			int a = obj.nextInt();

			System.out.println("Introduzca el segundo numero a sumar");
			int b = obj.nextInt();

			System.out.println("El resultado es =" + (a + b));
			break;

		case 3:
			maullar();
			break;

		case 4:
			obj.nextLine(); // limpia el salto de línea pendiente
			System.out.println("Introduzca un mensaje");
			String cadena = obj.nextLine();
			System.out.println("El mensaje es: " + cadena);
			break;

		case 5:
			System.out.println("Adios!");
			break;

		default:
			System.out.println("Opcion no valida");
		}

		obj.close();
	}

	private static void maullar() {
		System.out.println("Nya!");
	}
}