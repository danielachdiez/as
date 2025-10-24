package ejercicio13;

import utilidades.Leer;

/*
 * Crea un programa donde se introduzca un número entero y nos digas el día de la semana al
que pertenece.
 */

public class Principal {

	public static void main(String[] args) {

		String l = "Lunes", m = "Martes", x = "Miércoles", j = "Jueves", v = "Viernes", s = "Sábado", d = "Domingo";
		int num;

		System.out.println("Este programa dice que día de la semana pertenece un número");
		System.out.println("Introduzca un número: ");

		num = Leer.datoInt();

		switch (num) {
		case 1:
			System.out.printf("El número %d pertenece al día: %s.", num, l);

			break;
		case 2:
			System.out.printf("El número %d pertenece al día: %s.", num, m);

			break;
		case 3:
			System.out.printf("El número %d pertenece al día: %s.", num, x);

			break;
		case 4:
			System.out.printf("El número %d pertenece al día: %s.", num, j);

			break;
		case 5:
			System.out.printf("El número %d pertenece al día: %s.", num, v);

			break;
		case 6:
			System.out.printf("El número %d pertenece al día: %s.", num, s);

			break;
		case 7:
			System.out.printf("El número %d pertenece al día: %s.", num, d);

			break;

		default:
			System.out.printf("El número %d no pertenece a un día de la semana.", num);
			break;
		}

	}

}
