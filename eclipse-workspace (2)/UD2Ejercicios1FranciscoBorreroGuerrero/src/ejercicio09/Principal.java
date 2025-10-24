package ejercicio09;

import utilidades.Leer;

/*
 * Calcular el precio por entrar en el cine, pidiendo el número de entradas y el precio. Pedir el
día de la semana y si es miércoles (día del espectador) se aplicará un porcentaje de descuento
leído por teclado al total.
 */

public class Principal {

	public static void main(String[] args) {

		int entrada, dia, cien = 100;
		double precioEntrada, total, porce, descuento, totalDesc;

		System.out.println("Este programa calcula el precio por entrada\n");
		System.out.println("¿Cuántas entradas lleva?");
		entrada = Leer.datoInt();
		System.out.println("¿Cuánto vale una entrada?");
		precioEntrada = Leer.datoDouble();
		System.out.println("¿Qué día de la semana es? (Pulse el número)");
		System.out
				.println("\nLunes - 1\nMartes - 2\nMiércoles - 3\nJueves - 4\nViernes - 5\nSábado - 6\nDomingo - 7\n");
		dia = Leer.datoInt();

		total = entrada * precioEntrada;

		if (dia == 3) {
			System.out.println("¿Qué porcentaje de descuento tiene?");
			porce = Leer.datoDouble();

			descuento = (total * porce) / cien;
			totalDesc = total - descuento;

			System.out.printf("\nEl precio sin descuento es de: %.2f €", total);
			System.out.printf("\nDescuento del %.2f %% es: %.2f €", porce, descuento);
			System.out.printf("\nEl precio final es: %.2f €", totalDesc);

		} else {
			System.out.printf("\nEl precio es: %.2f €", total);

		}

	}

}
