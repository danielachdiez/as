package ejercicio02;

import utilidades.Leer;

/*
 * Leer dos números tipo double. Vamos a dividir el primero entre el segundo y se debe mostrar
un mensaje de error si el segundo es cero ANTES de hacer la operación. Si se puede hacer,
mostrar el resultado con dos decimales.
 */

public class Principal {

	public static void main(String[] args) {

		double num1, num2, resultado;

		System.out.println("Este programa divide\n");

		System.out.println("Introduzca el primer número: ");
		num1 = Leer.datoDouble();

		System.out.println("Introduzca el segundo número: ");
		num2 = Leer.datoDouble();

		if (num2 == 0) {
			System.out.println("Mete otro número diferente a 0");
		}

		else {
			resultado = num1 / num2;
			System.out.printf("El resultado es: %.2f", resultado);
		}

	}

}
