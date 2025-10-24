package ejercicio18;

import utilidades.Leer;

/*
 * Un trabajador necesita calcular su salario semanal, el cual se obtiene de la siguiente manera:
Si trabaja 40 horas o menos se le paga 16 euros por hora, si trabaja más de 40 horas se le paga
16 euros por cada una de las primeras 40 horas y 20 euros por cada hora extra. El programa
deberá pedir al usuario el número de horas trabajadas por el obrero en total y mostrar el salario
que le corresponde.
 */

public class Principal {

	public static void main(String[] args) {

		double salario, preNormal = 16, preExtra = 20;
		int repetir, horas, extras, tope = 40;

		System.out.println("Este programa calcula tu salario semanal");

		do {

			System.out.print("\nIntroduzca el número de horas trabajadas: ");
			horas = Leer.datoInt();

			if (horas <= tope) {

				salario = horas * preNormal;

			} else {

				extras = horas - tope;
				salario = (tope * preNormal) + (extras * preExtra);

			}
			System.out.printf("El salario semanal es: %.2f €", salario);
			System.out.println("\n\n¿Quiere calcular otro salario?\n(1. Para SI\t2. Para NO)");
			repetir = Leer.datoInt();

		} while (repetir == 1);

		System.out.println("¡¡Gracias por usar nuestro programa!!");

	}

}
