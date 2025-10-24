package ejercicio15;

import utilidades.Leer;

/*
 * Leer un número entero y mostrar su tabla de multiplicar.
 */

public class Principal {

	public static void main(String[] args) {

		int num = 1;

		while (num != 0) {
			System.out.println("\nEste programa te dice las tablas de multiplicar.");
			System.out.println("Escriba del 1 al 10 par saber las tablas\nPulse 0 para salir");
			num = Leer.datoInt();

			switch (num) {
			case 1:
				System.out.println("*** Tabla del 1 ***\n" + "1 × 0 = 0\r\n" + "1 × 1 = 1\r\n" + "1 × 2 = 2\r\n"
						+ "1 × 3 = 3\r\n" + "1 × 4 = 4\r\n" + "1 × 5 = 5\r\n" + "1 × 6 = 6\r\n" + "1 × 7 = 7\r\n"
						+ "1 × 8 = 8\r\n" + "1 × 9 = 9\r\n" + "1 × 10 = 10");

				break;
			case 2:
				System.out.println("*** Tabla del 2 ***\n" + "2 × 0 = 0\r\n" + "2 × 1 = 2\r\n" + "2 × 2 = 4\r\n"
						+ "2 × 3 = 6\r\n" + "2 × 4 = 8\r\n" + "2 × 5 = 10\r\n" + "2 × 6 = 12\r\n" + "2 × 7 = 14\r\n"
						+ "2 × 8 = 16\r\n" + "2 × 9 = 18\r\n" + "2 × 10 = 20");

				break;
			case 3:
				System.out.println("*** Tabla del 3 ***\n" + "3 × 0 = 0\r\n" + "3 × 1 = 3\r\n" + "3 × 2 = 6\r\n"
						+ "3 × 3 = 9\r\n" + "3 × 4 = 12\r\n" + "3 × 5 = 15\r\n" + "3 × 6 = 18\r\n" + "3 × 7 = 21\r\n"
						+ "3 × 8 = 24\r\n" + "3 × 9 = 27\r\n" + "3 × 10 = 30");

				break;
			case 4:
				System.out.println("*** Tabla del 4 ***\n" + "4 × 0 = 0\r\n" + "4 × 1 = 4\r\n" + "4 × 2 = 8\r\n"
						+ "4 × 3 = 12\r\n" + "4 × 4 = 16\r\n" + "4 × 5 = 20\r\n" + "4 × 6 = 24\r\n" + "4 × 7 = 28\r\n"
						+ "4 × 8 = 32\r\n" + "4 × 9 = 36\r\n" + "4 × 10 = 40");

				break;
			case 5:
				System.out.println("***Tabla del 5 ***\n" + "5 × 0 = 0\r\n" + "5 × 1 = 5\r\n" + "5 × 2 = 10\r\n"
						+ "5 × 3 = 15\r\n" + "5 × 4 = 20\r\n" + "5 × 5 = 25\r\n" + "5 × 6 = 30\r\n" + "5 × 7 = 35\r\n"
						+ "5 × 8 = 40\r\n" + "5 × 9 = 45\r\n" + "5 × 10 = 50");

				break;
			case 6:
				System.out.println("*** Tabla del 6 ***\n" + "6 × 0 = 0\r\n" + "6 × 1 = 6\r\n" + "6 × 2 = 12\r\n"
						+ "6 × 3 = 18\r\n" + "6 × 4 = 24\r\n" + "6 × 5 = 30\r\n" + "6 × 6 = 36\r\n" + "6 × 7 = 42\r\n"
						+ "6 × 8 = 48\r\n" + "6 × 9 = 54\r\n" + "6 × 10 = 60");

				break;
			case 7:
				System.out.println("*** Tabla del 7 ***\n" + "7 × 0 = 0\r\n" + "7 × 1 = 7\r\n" + "7 × 2 = 14\r\n"
						+ "7 × 3 = 21\r\n" + "7 × 4 = 28\r\n" + "7 × 5 = 35\r\n" + "7 × 6 = 42\r\n" + "7 × 7 = 49\r\n"
						+ "7 × 8 = 56\r\n" + "7 × 9 = 63\r\n" + "7 × 10 = 70");

				break;
			case 8:
				System.out.println("*** Tabla del 8 ***\n" + "8 × 0 = 0\r\n" + "8 × 1 = 8\r\n" + "8 × 2 = 16\r\n"
						+ "8 × 3 = 24\r\n" + "8 × 4 = 32\r\n" + "8 × 5 = 40\r\n" + "8 × 6 = 48\r\n" + "8 × 7 = 56\r\n"
						+ "8 × 8 = 64\r\n" + "8 × 9 = 72\r\n" + "8 × 10 = 80");

				break;
			case 9:
				System.out.println("*** Tabla del 9 ***\n" + "9 × 0 = 0\r\n" + "9 × 1 = 9\r\n" + "9 × 2 = 18\r\n"
						+ "9 × 3 = 27\r\n" + "9 × 4 = 36\r\n" + "9 × 5 = 45\r\n" + "9 × 6 = 54\r\n" + "9 × 7 = 63\r\n"
						+ "9 × 8 = 72\r\n" + "9 × 9 = 81\r\n" + "9 × 10 = 90");

				break;
			case 10:
				System.out.println("*** Tabla del 10 ***\n" + "10 × 0 = 0\r\n" + "10 × 1 = 10\r\n" + "10 × 2 = 20\r\n"
						+ "10 × 3 = 30\r\n" + "10 × 4 = 40\r\n" + "10 × 5 = 50\r\n" + "10 × 6 = 60\r\n"
						+ "10 × 7 = 70\r\n" + "10 × 8 = 80\r\n" + "10 × 9 = 90\r\n" + "10 × 10 = 100");

				break;

			case 0:
				System.out.println("Gracias por usar el programa. ¡Hasta pronto!");

				break;

			default:
				System.out.println("Número incorrecto");
				break;
			}

		}

	}

}
