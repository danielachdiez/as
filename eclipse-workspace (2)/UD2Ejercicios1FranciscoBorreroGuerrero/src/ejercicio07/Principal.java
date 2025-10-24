package ejercicio07;

import utilidades.Leer;

/*
 * Calcular el precio final de una compra de un solo producto, pidiendo por teclado el precio del
producto, la cantidad que se lleva y el porcentaje de descuento que se le aplica, pero solo si el
total es mayor de 100 €. Si no es superior, se mostrará el mensaje "No hay descuento".
 */

public class Principal {

	public static void main(String[] args) {

		double precio, descu, total, totalDescu, totalDescu2;
		int cantidad, cien = 100;

		System.out.println("Este programa calcula el precio\n");
		System.out.println("Introduzca la cantidad que lleva: ");
		cantidad = Leer.datoInt();

		System.out.println("Introduzca el precio por producto: ");
		precio = Leer.datoDouble();

		total = cantidad * precio;

		if (total > cien) {
			System.out.println("¿Qué descuento tiene?");
			descu = Leer.datoDouble();

			totalDescu = (total * descu) / cien;
			totalDescu2 = total - totalDescu;

			System.out.printf("El total de su compra con descuento es: %.2f €\n", totalDescu2);
			System.out.printf("Sin descuento sería: %.2f €", total);

		} else {
			System.out.printf("Como no tiene descuento su precio es de: %.2f €", total);
		}

	}

}
