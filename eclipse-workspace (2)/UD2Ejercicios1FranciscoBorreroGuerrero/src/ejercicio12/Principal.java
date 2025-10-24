package ejercicio12;

import utilidades.Leer;

/*
 * Realizar un programa dirigido por menús que solicite el peso de una persona, y escriba por
pantalla su peso en cualquier planeta del Sistema Solar. Las equivalencias son las siguientes
(basta con multiplicar el peso de la persona en la tierra por la constante de equivalencia):
 */

public class Principal {

	public static void main(String[] args) {

		int opcion, opcion2;
		double masa, peso;
		double mercurio = 0.38, venus = 0.91, tierra = 1, marte = 2.53, jupiter = 2.53, saturno = 1.06, urano = 0.92,
				neptuno = 1.2;
		String planeta1 = "Mercurio", planeta2 = "Venus", planeta3 = "Tierra", planeta4 = "Marte", planeta5 = "Júpiter",
				planeta6 = "Saturno", planeta7 = "Urano", planeta8 = "Neptuno";

		System.out.println("Este programa calcula su peso en los diferentes planetas\n");

		System.out.println("Diga su masa en kg");
		masa = Leer.datoDouble();

		System.out.println("Y ahora el planeta donde conocer su peso:");

		System.out.println("Pulse 1 para " + planeta1);
		System.out.println("Pulse 2 para " + planeta2);
		System.out.println("Pulse 3 para " + planeta3);
		System.out.println("Pulse 4 para " + planeta4);
		System.out.println("Pulse 5 para " + planeta5);
		System.out.println("Pulse 6 para " + planeta6);
		System.out.println("Pulse 7 para " + planeta7);
		System.out.println("Pulse 8 para " + planeta8);

		opcion = Leer.datoInt();

		// Opcion solo es el nombre de una variable, no es un boleano.

		switch (opcion) {

		case 1:
			peso = masa * mercurio;

			System.out.println("¿En que idioma quiere el resultado?");
			System.out.println("Pulse 1 para Inglés");
			System.out.println("Pulse 2 para Español");
			opcion2 = Leer.datoInt();
			switch (opcion2) {

			case 1:
				System.out.printf("Your weight on %s is: %.2f N\n", planeta1, peso);
				break;

			case 2:
				System.out.printf("Su peso en %s es: %.2f N\n", planeta1, peso);
				break;

			}
			break;

		case 2:
			peso = masa * venus;
			System.out.printf("Su peso en Venus es: %.2f N\n", peso);
			break;

		case 3:
			peso = masa * tierra;
			System.out.printf("Su peso en la Tierra es: %.2f N\n", peso);
			break;

		case 4:
			peso = masa * marte;
			System.out.printf("Su peso en Marte es: %.2f N\n", peso);
			break;

		case 5:
			peso = masa * jupiter;
			System.out.printf("Su peso en Júpiter es: %.2f N\n", peso);
			break;

		case 6:
			peso = masa * saturno;
			System.out.printf("Su peso en Saturno es: %.2f N\n", peso);
			break;

		case 7:
			peso = masa * urano;
			System.out.printf("Su peso en Urano es: %.2f N\n", peso);
			break;

		case 8:
			peso = masa * neptuno;
			System.out.printf("Su peso en Neptuno es: %.2f N\n", peso);
			break;

		default:
			System.out.println("Opción inválida");
			break;

		}
		System.out.println("\nGracias por usar nuestro peso");
	}

}
