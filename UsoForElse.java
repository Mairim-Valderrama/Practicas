package Practicas;
import java.util.Scanner;
public class UsoForElse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Scanner obj=new Scanner(System.in);
        boolean bandera = true;
        
        for (int x=0; x<=10;x++) { 
        System.out.println("Este es el valor del de la variable de control x: "+x);
        int enteroInterno = obj.nextInt();
        System.out.println("El valor leido fue "+enteroInterno);
	}
        System.out.println("Salio del ciclo for");	
        
    //Ciclo do while
        do {
        System.out.println("Para salir del ciclo Do while escriba S, para seguir en el ciclo escriba N");
        char caracterInterno = obj.next().charAt(0);
        if (caracterInterno == 'S')
        	bandera = false;
        else if (caracterInterno == 'N')
        	bandera = true;
        else
        	System.out.println("No se eligio ninguna de las opciones indicadas");	
        }while (bandera == true);
    	System.out.println("Salio del ciclo do while");	

        
      //Ciclo while
      System.out.println("Desesa ejecutar el ciclo while? Si/escriba true, NO/escriba false ");
      bandera = obj.nextBoolean();

      while(bandera == true) {
          System.out.println("Hola! Desea seguir ejecutando el ciclo While? treu/false ");
          bandera = obj.nextBoolean();
      }
  	System.out.println("Salio del ciclo while");	
  	obj.close();
  } 
	
} 

