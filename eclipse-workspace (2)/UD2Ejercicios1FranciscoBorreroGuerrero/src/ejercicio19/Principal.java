package ejercicio19;

import utilidades.Leer;

public class Principal {

	public static void main(String[] args) {

		int repetir;
		double salario, fijo = 1000, porce = 20, cien = 100, ventas, comision;

		System.out.println("Este programa calcula el salario mensual de un vendedor");

		do {
			System.out.println("\nIntroduce las ventas de este mes (en €): ");
			ventas = Leer.datoDouble();

			comision = ventas * (porce / cien);
			salario = fijo + comision;

			System.out.println("\n--- Resumen de Salario ---");
			System.out.printf("Sueldo fijo: %.2f €\n", fijo);
			System.out.printf("Comisión (20%% de las ventas): %.2f €\n", comision);
			System.out.printf("Salario total del mes: %.2f €\n", salario);

			System.out.println("\n¿Quiere calcular otro salario?");
			System.out.println("Pulse 1 para SÍ o cualquier otro número para NO:");
			repetir = Leer.datoInt();

		} while (repetir == 1);
		System.out.println("Gracias por usar nuestro programa. ¡Hasta pronto!");
	}
}
