package ejercicio20;

import utilidades.Leer;

/*
 * Haga un programa de la interfaz de un cajero automático. Tendrá las opciones, ver saldo,
retirar dinero, comprar entradas e ingresar dinero. En cada opción se pedirán los datos
necesarios y se realizarán las operaciones adecuadas. El coste de las entradas se debe restar al
saldo de dicha cuenta. La cuenta será creada por nosotros con un saldo inicial concreto.
 */

public class Principal {

	public static void main(String[] args) {

		double saldo = 1000, retirar, ingresar, precioEntrada, totalEntradas;
		int salir = 1, opcion, numEntradas;

		System.out.println("*** Bienvenido/a al cajero Salesianos ***\n");

		do {

			System.out.println("\nPulse la opción deseada:\n");
			System.out.println("1. Ver saldo");
			System.out.println("2. Retirar dinero");
			System.out.println("3. Comprar entradas");
			System.out.println("4. Ingresar dinero");
			System.out.println("0. Para salir");
			opcion = Leer.datoInt();

			switch (opcion) {
			case 1:
				System.out.printf("Su saldo es de: %.2f €", saldo);

				break;

			case 2:
				System.out.print("Ingrese la cantidad a retirar: ");
				retirar = Leer.datoDouble();
				if (retirar <= 0) {
					System.out.println("La cantidad debe ser mayor que cero");
				} else if (retirar > saldo) {
					System.out.println("Saldo insuficiente");
				} else {
					saldo -= retirar;
					System.out.printf("Ha retirado %.2f €. Nuevo saldo: %.2f €\n", retirar, saldo);
				}
				break;

			case 3:
				System.out.print("Ingrese el número de entradas a comprar: ");
				numEntradas = Leer.datoInt();
				System.out.print("Ingrese el precio por entrada: ");
				precioEntrada = Leer.datoDouble();

				if (numEntradas <= 0 || precioEntrada <= 0) {
					System.out.println("Datos no válidos");
				} else {
					totalEntradas = numEntradas * precioEntrada;
					if (totalEntradas > saldo) {
						System.out.println("Saldo insuficiente para realizar la compra");
					} else {
						saldo -= totalEntradas;
						System.out.printf("Ha comprado %d entradas por %.2f €. Nuevo saldo: %.2f €\n", numEntradas,
								totalEntradas, saldo);
					}
				}

				break;

			case 4:
				System.out.print("Ingrese la cantidad a ingresar: ");
				ingresar = Leer.datoDouble();
				if (ingresar <= 0) {
					System.out.println("La cantidad debe ser mayor que cero");
				} else {
					saldo += ingresar;
					System.out.printf("Ha ingresado %.2f €. Nuevo saldo: %.2f €\n", ingresar, saldo);
				}
				break;

			case 0:
				System.out.println("Gracias por usar el cajero. ¡Hasta pronto!");

				break;

			default:
				System.out.println("Opción no válida. Intente nuevamente");
				break;
			}

			System.out.print("\n¿Quiere hacer otra operación? Pulse 1 para SI otro número para NO: ");
			salir = Leer.datoInt();

		} while (salir == 1);

		System.out.println("Gracias por usar el cajero. ¡Hasta pronto!");

	}

}
