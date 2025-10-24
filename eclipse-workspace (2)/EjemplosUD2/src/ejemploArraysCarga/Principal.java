package ejemploArraysCarga;

import java.util.Iterator;

import utilidades.Leer;

public class Principal {

	public static void main(String[] args) {

		int[] listado;
		int tam;

		System.out.println("Introduzca el tamaño: ");
		tam = Leer.datoInt();

		listado = new int[tam];

		// Cargar el array
		// Cuando en un array la i dentro de los corchetes tiene que ser la misma
		// variable que la del for

		// Bucle para rellenar
		for (int i = 0; i < listado.length; i++) {
			System.out.printf("\nIntroduzca el %dº número: ", i + 1);
			listado[i] = Leer.datoInt();
		}

		// Bucle para mostrar
		for (int i = 0; i < listado.length; i++) {
			System.out.println("Valor: " + listado[i]);

		}

	}

}
