package ejemploCondicionales;

import utilidades.Leer;

public class Principal {

	public static void main(String[] args) {

		int edad, mayoria = 18;

		System.out.println("Introduzca su edad: ");
		edad = Leer.datoInt();

		if (edad >= mayoria) {
			System.out.println("Puede entrar");
		} else {
			System.out.println("No puede entrar");
		}

		System.out.println("\nGracias por usar el programa");

	}

}
