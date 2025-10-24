package ejemploFor;

import java.util.Iterator;

import utilidades.Leer;

public class Principal {

	public static void main(String[] args) {

		int tope;
		String frase;

		System.out.println("Escribo frases varias veces");
		System.out.println("¿Cuántas veces quieres repetir?");
		tope = Leer.datoInt();
		System.out.println("¿Qué frase quieres repetir?");
		frase = Leer.dato();

		for (int i = 0; i < tope; i++) {

			System.out.println((i + 1) + (" ") + frase);

		}
	}

}
