package ejercicio21;

import utilidades.Leer;

/*
 * Realizar una “mini-calculadora”, que realice las siguientes operaciones: suma, resta,
multiplicación, división y decir si un número es par o impar. Se hará con un menú, y se pedirá
en cada caso del switch los datos necesarios para realizar las operaciones. Se valorarán las
comprobaciones que se hagan sobre los datos introducidos (por ejemplo, no dividir por cero).
 */

public class Principal {

	public static void main(String[] args) {

		double num1, num2;
		double resuSuma, resuResta, resuMulti, resuDiv;
		int opcion, num;

		do {
			System.out.println("\n\n --- Mini Calculadora ---");
			System.out.println("1. Suma");
			System.out.println("2. Resta");
			System.out.println("3. Multiplicación");
			System.out.println("4. División");
			System.out.println("5. Par o impar");
			System.out.println("0. Salir");
			System.out.println("Elegir opción: ");
			opcion = Leer.datoInt();

			switch (opcion) {

			case 1:
				System.out.println("Introduce el primer número: ");
				num1 = Leer.datoDouble();
				System.out.println("Introduce el segundo número: ");
				num2 = Leer.datoDouble();
				resuSuma = num1 + num2;
				System.out.printf("\nResultado: %.2f", resuSuma);
				break;

			case 2:
				System.out.println("Introduce el primer número: ");
				num1 = Leer.datoDouble();
				System.out.println("Introduce el segundo número: ");
				num2 = Leer.datoDouble();
				resuResta = num1 - num2;
				System.out.printf("\nResultado: %.2f", resuResta);
				break;

			case 3:
				System.out.println("Introduce el primer número: ");
				num1 = Leer.datoDouble();
				System.out.println("Introduce el segundo número: ");
				num2 = Leer.datoDouble();
				resuMulti = num1 * num2;
				System.out.printf("\nResultado: %.2f", resuMulti);

				break;

			case 4:
				System.out.println("Introduce el dividendo: ");
				num1 = Leer.datoDouble();
				System.out.println("Introduce el divisor: ");
				num2 = Leer.datoDouble();
				if (num2 != 0) {
					resuDiv = num1 / num2;
					System.out.printf("\nResultado: %.2f", resuDiv);
				} else {
					System.out.println("Error: No se puede dividir por cero");
				}

				break;

			case 5:
				System.out.println("Introduce un número entero: ");
				num = Leer.datoInt();
				if (num % 2 == 0) {
					System.out.println(num + " es par");

				} else {
					System.out.println(num + " es impar");
				}

				break;

			case 0:
				System.out.println("Gracias por usar nuestro programa");

				break;

			default:
				System.out.println("Número erróneo");
				break;
			}

		} while (opcion != 0);

	}

}
