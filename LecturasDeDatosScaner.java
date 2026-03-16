package Practicas;

import java.util.Scanner;

public class LecturasDeDatosScaner {

	public static void main(String[] args) {
		try (// TODO Auto-generated method stub
		Scanner obj = new Scanner(System.in)) {
			//Cadena
			System.out.println("Por favor introduzca una cadena");
			String cadena = obj.nextLine();
			System.out.println("Yo soy el valor de la variable cadena "+cadena);
			//Entero
			System.out.println("Por favor introduzca un numero entero ");
			int entero = obj.nextInt();
			System.out.println("Yo soy el valor del numero entero "+entero);
			//Doble
			System.out.println("Por favor introduzca un numero del tipo doble");
			double doble = obj.nextDouble();
			System.out.println("Yo soy el valor de la variable doble "+doble);
			//Caracter
			System.out.println("Por favor introduzca un caracter");
			char caracter = obj.next().charAt(0);
			System.out.println("Este es el valor del caracter "+caracter);
		}
	    System.out.println("Este es el un nuevo cambio "); //Esto es un test para hacer un commit
		//Esto es un comentario
		/* esto es un comentario
		 * en
		 * bloque
		 * 
		 * 
		 **/
	}

}
