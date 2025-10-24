package ejercicio16;

import utilidades.Leer;

/*
 * Leer una secuencia de 10 números y mostrar solo la suma y el producto de todos ellos.
 */

public class Principal {

	public static void main(String[] args) {

		int tope = 10;
		double numero, suma = 0, producto = 1;

		for (int i = 0; i < tope; i++) {

			System.out.printf("\nDiga el %dº número", (i + 1));
			numero = Leer.datoDouble();
			suma += numero;
			producto *= numero;

		}

		System.out.printf("\nLa suma de todos los números: %.2f", suma);
		System.out.printf("\nEl producto de todos los números: %.2f", producto);

	}

}
