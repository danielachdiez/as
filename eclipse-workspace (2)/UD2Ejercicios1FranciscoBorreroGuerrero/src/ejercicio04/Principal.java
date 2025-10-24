package ejercicio04;

import utilidades.Leer;

/*
 * Leer un número que será la cantidad de dinero que una persona quiere retirar de su cuenta
bancaria. Mostrar un mensaje diciendo que “no es posible” si la cantidad que se quiere retirar
es mayor que el saldo de la cuenta y el nuevo saldo si se ha podido retirar.
 */

public class Principal {

	public static void main(String[] args) {

		double saldo = 1500, retirar, saldoNuevo;

		System.out.println("Buenas, ¿cuánto quiere retirar?");
		retirar = Leer.datoDouble();

		if (retirar <= saldo) {
			saldoNuevo = saldo - retirar;
			System.out.printf("\n*** Completado ***\n\nSu nuevo saldo es: %.2f €", saldoNuevo);
		} else {
			System.out.println("No es posible completar la operación");
		}

	}

}
