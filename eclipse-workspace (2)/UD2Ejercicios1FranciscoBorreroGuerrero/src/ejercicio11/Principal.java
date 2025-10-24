package ejercicio11;

import utilidades.Leer;

/*
 * 11. Mostrar en pantalla un menú de un cine con 4 salas y las películas que se proyectan en cada
una. Se debe leer la sala deseada y mostrar:
a. Un mensaje con el precio de la entrada, que será diferente en cada sala (por ejemplo,
sala vip, sala 3D, sala normal y sala para niños).
b. Pedir el número de entradas.
c. Calcular el precio final y mostrarlo.
 */

public class Principal {

	public static void main(String[] args) {

		String peli1 = "Se7en", peli2 = "Interstellar", peli3 = "Seven Samurai", peli4 = "Oppenheimer";
		String sala1 = "Sala Vip", sala2 = "Sala 3D", sala3 = "Sala Normal", sala4 = "Sala para niños";
		double precioS1 = 13.50, precioS2 = 12, precioS3 = 10.99, precioS4 = 8.50, total;
		int sala, tipoSala, cantidad;

		System.out.println("***** Cine Mucho Cine *****");
		System.out.println("\nElija la sala: \n");
		System.out.println("Sala 1: " + peli1);
		System.out.println("Sala 2: " + peli2);
		System.out.println("Sala 3: " + peli3);
		System.out.println("Sala 4: " + peli4);
		sala = Leer.datoInt();

		switch (sala) {
		case 1:
			System.out.println("¿Qué tipo de sala quiere?\n");
			System.out.printf("1- %s: %.2f € la entrada.", sala1, precioS1);
			System.out.printf("\n2- %s: %.2f € la entrada.", sala2, precioS2);
			System.out.printf("\n3- %s: %.2f € la entrada.", sala3, precioS3);
			System.out.printf("\n4- %s: %.2f € la entrada.", sala4, precioS4);
			tipoSala = Leer.datoInt();

			switch (tipoSala) {
			case 1:
				System.out.printf("¿Cuántas entradas para la %s quiere?", sala1);
				cantidad = Leer.datoInt();
				total = precioS1 * cantidad;
				System.out.printf("\nEl precio para ver %s en la %s es de: %.2f €", peli1, sala1, total);

				break;
			case 2:
				System.out.printf("¿Cuántas entradas para la %s quiere?", sala2);
				cantidad = Leer.datoInt();
				total = precioS2 * cantidad;
				System.out.printf("\nEl precio para ver %s en la %s es de: %.2f €", peli1, sala2, total);

				break;
			case 3:
				System.out.printf("¿Cuántas entradas para la %s quiere?", sala3);
				cantidad = Leer.datoInt();
				total = precioS3 * cantidad;
				System.out.printf("\nEl precio para ver %s en la %s es de: %.2f €", peli1, sala3, total);

				break;
			case 4:
				System.out.printf("¿Cuántas entradas para la %s quiere?", sala4);
				cantidad = Leer.datoInt();
				total = precioS4 * cantidad;
				System.out.printf("\nEl precio para ver %s en la %s es de: %.2f €", peli1, sala4, total);

				break;

			default:
				System.out.println("Esa sala no existe");
				break;
			}

			break;

		case 2:
			System.out.println("¿Qué tipo de sala quiere?\n");
			System.out.printf("1- %s: %.2f € la entrada.", sala1, precioS1);
			System.out.printf("\n2- %s: %.2f € la entrada.", sala2, precioS2);
			System.out.printf("\n3- %s: %.2f € la entrada.", sala3, precioS3);
			System.out.printf("\n4- %s: %.2f € la entrada.", sala4, precioS4);
			tipoSala = Leer.datoInt();

			switch (tipoSala) {
			case 1:
				System.out.printf("¿Cuántas entradas para la %s quiere?", sala1);
				cantidad = Leer.datoInt();
				total = precioS1 * cantidad;
				System.out.printf("\nEl precio para ver %s en la %s es de: %.2f €", peli2, sala1, total);

				break;
			case 2:
				System.out.printf("¿Cuántas entradas para la %s quiere?", sala2);
				cantidad = Leer.datoInt();
				total = precioS2 * cantidad;
				System.out.printf("\nEl precio para ver %s en la %s es de: %.2f €", peli2, sala2, total);

				break;
			case 3:
				System.out.printf("¿Cuántas entradas para la %s quiere?", sala3);
				cantidad = Leer.datoInt();
				total = precioS3 * cantidad;
				System.out.printf("\nEl precio para ver %s en la %s es de: %.2f €", peli2, sala3, total);

				break;
			case 4:
				System.out.printf("¿Cuántas entradas para la %s quiere?", sala4);
				cantidad = Leer.datoInt();
				total = precioS4 * cantidad;
				System.out.printf("\nEl precio para ver %s en la %s es de: %.2f €", peli2, sala4, total);

				break;

			default:
				System.out.println("Esa sala no existe");
				break;
			}

			break;
		case 3:
			System.out.println("¿Qué tipo de sala quiere?\n");
			System.out.printf("1- %s: %.2f € la entrada.", sala1, precioS1);
			System.out.printf("\n2- %s: %.2f € la entrada.", sala2, precioS2);
			System.out.printf("\n3- %s: %.2f € la entrada.", sala3, precioS3);
			System.out.printf("\n4- %s: %.2f € la entrada.", sala4, precioS4);
			tipoSala = Leer.datoInt();

			switch (tipoSala) {
			case 1:
				System.out.printf("¿Cuántas entradas para la %s quiere?", sala1);
				cantidad = Leer.datoInt();
				total = precioS1 * cantidad;
				System.out.printf("\nEl precio para ver %s en la %s es de: %.2f €", peli3, sala1, total);

				break;
			case 2:
				System.out.printf("¿Cuántas entradas para la %s quiere?", sala2);
				cantidad = Leer.datoInt();
				total = precioS2 * cantidad;
				System.out.printf("\nEl precio para ver %s en la %s es de: %.2f €", peli3, sala2, total);

				break;
			case 3:
				System.out.printf("¿Cuántas entradas para la %s quiere?", sala3);
				cantidad = Leer.datoInt();
				total = precioS3 * cantidad;
				System.out.printf("\nEl precio para ver %s en la %s es de: %.2f €", peli3, sala3, total);

				break;
			case 4:
				System.out.printf("¿Cuántas entradas para la %s quiere?", sala4);
				cantidad = Leer.datoInt();
				total = precioS4 * cantidad;
				System.out.printf("\nEl precio para ver %s en la %s es de: %.2f €", peli3, sala4, total);

				break;

			default:
				System.out.println("Esa sala no existe");
				break;
			}

			break;
		case 4:
			System.out.println("¿Qué tipo de sala quiere?\n");
			System.out.printf("1- %s: %.2f € la entrada.", sala1, precioS1);
			System.out.printf("\n2- %s: %.2f € la entrada.", sala2, precioS2);
			System.out.printf("\n3- %s: %.2f € la entrada.", sala3, precioS3);
			System.out.printf("\n4- %s: %.2f € la entrada.", sala4, precioS4);
			tipoSala = Leer.datoInt();

			switch (tipoSala) {
			case 1:
				System.out.printf("¿Cuántas entradas para la %s quiere?", sala1);
				cantidad = Leer.datoInt();
				total = precioS1 * cantidad;
				System.out.printf("\nEl precio para ver %s en la %s es de: %.2f €", peli4, sala1, total);

				break;
			case 2:
				System.out.printf("¿Cuántas entradas para la %s quiere?", sala2);
				cantidad = Leer.datoInt();
				total = precioS2 * cantidad;
				System.out.printf("\nEl precio para ver %s en la %s es de: %.2f €", peli4, sala2, total);

				break;
			case 3:
				System.out.printf("¿Cuántas entradas para la %s quiere?", sala3);
				cantidad = Leer.datoInt();
				total = precioS3 * cantidad;
				System.out.printf("\nEl precio para ver %s en la %s es de: %.2f €", peli4, sala3, total);

				break;
			case 4:
				System.out.printf("¿Cuántas entradas para la %s quiere?", sala4);
				cantidad = Leer.datoInt();
				total = precioS4 * cantidad;
				System.out.printf("\nEl precio para ver %s en la %s es de: %.2f €", peli4, sala4, total);

				break;

			default:
				System.out.println("Esa sala no existe");
				break;
			}

			break;

		default:
			System.out.println("Esa sala no existe");
			break;
		}

	}

}
