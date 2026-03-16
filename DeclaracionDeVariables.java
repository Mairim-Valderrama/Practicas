package Practicas;

public class DeclaracionDeVariables {

	public static void main(String[] args) {
        String cadena = "Yo soy una cadena";
        System.out.println(cadena);
        int entero = 5;
        System.out.println("Este es un numero entero: "+ entero);
        float flotante = 5;
        System.out.println ("Este es un numero flotante: " + flotante);
        char caracter = 'a';
        System.out.println ("Este es un caracter: " + caracter);
        boolean booleanoVerdadero = true;
        boolean booleanoFalso = false;
        System.out.println ("Yo soy un booleano verdadero: "+booleanoVerdadero+" y yo soy el booleano falso: " +booleanoFalso);
        String cadena2 = ", y yo soy otra cadena.";
        System.out.println (cadena+cadena2);
        String cadena3 = cadena+cadena2;
        System.out.println ("Esta es la cadena 3: " +cadena3);
        
        //Con esta cadena uniremos todas las cadenas en una sola instrucción.
        String cadena4 = "" + entero + " " + flotante + " " + caracter + " " 
                + booleanoVerdadero + " " + booleanoFalso + " " 
                + cadena + " " + cadena2 + " " + cadena3;
        System.out.println("Esta es la cadena 4: " + cadena4);
	}
}
