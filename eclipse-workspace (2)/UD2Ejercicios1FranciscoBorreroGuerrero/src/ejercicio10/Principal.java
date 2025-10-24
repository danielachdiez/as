package ejercicio10;

import utilidades.Leer;

/*
 * Implementar un programa que calcule el índice de masa corporal (IMC) de una persona y diga
en qué estado se encuentra dependiendo del resultado, según la tabla. El IMC se calcula
dividiendo el peso de una persona en kg entre la altura en metros al cuadrado,
 */

public class Principal {

	public static void main(String[] args) {

		double peso, altura, total;
		int exp = 2;

		System.out.println("Este programa calcula el índice de masa corporal (IMC) de una persona");
		System.out.println("Ingrese el peso en Kg: ");
		peso = Leer.datoDouble();
		System.out.println("Ingrese la altura en metros: ");
		altura = Leer.datoDouble();

		total = peso / Math.pow(altura, exp);

		if (peso <= 0 || altura <= 0) {

			System.out.println("Error: el peso y la altura deben ser mayores que cero");

		} else if (total < 16) {

			System.out.printf("Su IMC es %.2f\nDiagnóstico: Criterio de ingreso en hospital", total);

		} else if (total < 17) {

			System.out.printf("Su IMC es %.2f\nDiagnóstico: Infrapeso", total);

		} else if (total < 18) {

			System.out.printf("Su IMC es %.2f\nDiagnóstico: Bajo peso", total);

		} else if (total < 25) {

			System.out.printf("Su IMC es %.2f\nDiagnóstico: Peso normal (saludable)", total);

		} else if (total < 30) {

			System.out.printf("Su IMC es %.2f\nDiagnóstico: Sobrepeso (Obesidad de grado I)", total);

		} else if (total < 35) {

			System.out.printf("Su IMC es %.2f\nDiagnóstico: Sobrepeso crónico (Obesidad de grado II)", total);

		} else if (total < 40) {

			System.out.printf("Su IMC es %.2f\nDiagnóstico: Obesidad premórbida (Obesidad de grado III)", total);

		} else if (total >= 40) {

			System.out.printf("Su IMC es %.2f\nDiagnóstico: Obesidad mórbida (Obesidad de grado IV)", total);

		}

	}

}
