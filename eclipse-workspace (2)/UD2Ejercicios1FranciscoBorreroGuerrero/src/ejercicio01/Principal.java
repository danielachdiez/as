package ejercicio01;

import utilidades.Leer;

public class Principal {

	public static void main(String[] args) {

		int num1, num2;

		System.out.println("Introduzca el primer número: ");
		num1 = Leer.datoInt();

		System.out.println("Introduzca el segundo número: ");
		num2 = Leer.datoInt();

		if (num1 > num2) {
			System.out.printf("El número mayor es: %d", num1);

		} else if (num1 < num2) {

			System.out.printf("El número mayor es: %d", num2);

		} else {
			System.out.println("Son iguales");

		}
	}
}
