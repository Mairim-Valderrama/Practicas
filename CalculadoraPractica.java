package Practicas;

import java.util.Scanner;

public class CalculadoraPractica {

	public static void main(String[] args) {

		Scanner obj = new Scanner(System.in);
		int opcion = 0;

		while(opcion != 5) {

			System.out.println("CALCULADORA");
			System.out.println("1. Suma");
			System.out.println("2. Resta");
			System.out.println("3. Multiplicacion");
			System.out.println("4. Division");
			System.out.println("5. Salir");

			System.out.println("Seleccione una opcion:");

			if(obj.hasNextInt()) {
				opcion = obj.nextInt();
			} else {
				System.out.println("Error: Debe introducir un numero.");
				obj.next(); 
				continue;
			}

			if(opcion >= 1 && opcion <= 4) {

				System.out.println("¿Cuantos numeros desea usar? (minimo 2, maximo 4)");

				if(!obj.hasNextInt()) {
					System.out.println("Debe introducir un numero.");
					obj.next();
					continue;
				}

				int cantidad = obj.nextInt();

				if(cantidad < 2 || cantidad > 4) {
					System.out.println("Cantidad no valida");
				}

				else {

					System.out.println("Introduzca el primer numero");

					if(!obj.hasNextDouble()) {
						System.out.println("Debe introducir un numero valido");
						obj.next();
						continue;
					}

					double resultado = obj.nextDouble();

					for(int i = 2; i <= cantidad; i++) {

						System.out.println("Introduzca el numero " + i);

						if(!obj.hasNextDouble()) {
							System.out.println("Debe introducir un numero valido");
							obj.next();
							i--;
							continue;
						}

						double num = obj.nextDouble();

						switch(opcion) {

						case 1:
							resultado = resultado + num;
							break;

						case 2:
							resultado = resultado - num;
							break;

						case 3:
							resultado = resultado * num;
							break;

						case 4:
							if(num != 0)
								resultado = resultado / num;
							else
								System.out.println("No se puede dividir entre 0");
							break;
						}
					}

					System.out.println("El resultado es = " + resultado);
				}

			}

			else if(opcion == 5) {
				System.out.println("Programa terminado");
			}

			else {
				System.out.println("Opcion no valida");
			}
		}

		obj.close();
	}
}