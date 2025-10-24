package ejercicio14;

import utilidades.Leer;

/*
 * Crea un programa en el que se lea un número entero por teclado y diga cuántos días tiene el
mes que corresponde a ese día. Intenta mejorar el programa leyendo también el año, para
poder tener en cuenta si febrero tiene 28 ó 29 días.
 */

public class Principal {

	public static void main(String[] args) {

		int mes, year, dias = 0;

		System.out.print("Introduce el número del mes (1-12): ");
		mes = Leer.datoInt();
		System.out.print("Introduce el año: ");
		year = Leer.datoInt();

		switch (mes) {
		case 1:
		case 3:
		case 5:
		case 7:
		case 8:
		case 10:
		case 12:
			dias = 31;
			break;
		case 4:
		case 6:
		case 9:
		case 11:
			dias = 30;
			break;
		case 2:

			if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
				dias = 29;
			} else {
				dias = 28;
			}
			break;
		default:
			System.out.println("Número de mes no válido.");

			break;

		}

		System.out.printf("\nEl mes %d del año %d tiene %d días.", mes, year, dias);

	}
}
