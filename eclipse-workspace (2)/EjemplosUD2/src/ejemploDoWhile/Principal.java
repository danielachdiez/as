package ejemploDoWhile;

import utilidades.Leer;

public class Principal {

	public static void main(String[] args) {

		int caso;

		System.out.println("Buenas, muestro un chiste o un refrán");

		do {
			System.out.println("Pulse 1 para un chiste.\n\nPulse 2 para un refrán.\n\nPulse 0 para salir");
			caso = Leer.datoInt();

			switch (caso) {

			case 1:
				System.out.println("¿Cómo pasa Superman entre la gente?\nCon su-permiso\n");
				break;

			case 2:
				System.out.println("En boca cerrada no entran moscas\n");
				break;

			case 0:
				System.out.println("Gracias por usar nuestro programa");
				break;

			default:
				System.out.println("Número erróneo\n");
				break;
			}

		} while (caso != 0);

	}

}
