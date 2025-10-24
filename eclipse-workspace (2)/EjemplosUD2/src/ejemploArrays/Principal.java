package ejemploArrays;

import utilidades.Leer;

public class Principal {

	public static void main(String[] args) {

		// En estas líneas declaramos

		int[] edades2 = { 22, 32, 43, 2, 6, 7, 22 }; // Asi se inicializa
		int tam;
		int[] edades;

		System.out.println("¿Cuántas edades va a guardar?");
		tam = Leer.datoInt();

		// Instanciamos (como inicializar) el array

		edades = new int[tam];

		edades[0] = 22;

		System.out.println(edades[0]);

		// Para imprimir todo

		for (int i = 0; i < edades2.length; i++) {

			System.out.printf("\nEl varlor del %dº número es: %d", i + 1, edades2[i]);

		}

	}

}
