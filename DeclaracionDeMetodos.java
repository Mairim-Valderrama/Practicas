package Practicas;

import java.util.Scanner;

public class DeclaracionDeMetodos {
    
    public static int enteroGlobalEstatico;
    public int enteroGlobalNoEstatico;
    Scanner obj = new Scanner(System.in);

    public static void main(String[] args) {

        DeclaracionDeMetodos objeto = new DeclaracionDeMetodos();
        int enteroLocal;

        System.out.println("Por favor introduzca el valor de la variable global");
        enteroGlobalEstatico = objeto.obj.nextInt();

        System.out.println("Ahora introduzca el valor de la variable local");
        enteroLocal = objeto.obj.nextInt();

        System.out.println("El resultado de la suma es=" + sumaEstatica(enteroGlobalEstatico, enteroLocal));

        System.out.println("Ahora llamando al metodo no estatico");
        System.out.println("El resultado de la suma es=" + objeto.sumaNoEstatica(enteroGlobalEstatico, enteroLocal));

        objeto.multiplicacion();
    }

    public static int sumaEstatica(int a, int b) {
        System.out.println("Este es el metodo sumaEstatica");
        return (a + b);
    }

    public int sumaNoEstatica(int a, int b) {
        System.out.println("Este es el metodo sumaNoEstatica");
        return (a + b);
    }

    public void multiplicacion() {
        System.out.println("Por favor introduzca un numero");
        int a = obj.nextInt();

        System.out.println("Introduzca el segundo numero a multiplicar");
        enteroGlobalNoEstatico = obj.nextInt();

        System.out.println("El resultado de la multiplicacion es=" + (a * enteroGlobalNoEstatico));
    }
}
