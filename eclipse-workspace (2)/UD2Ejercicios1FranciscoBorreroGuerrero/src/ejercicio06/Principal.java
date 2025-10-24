package ejercicio06;

import utilidades.Leer;

/*
 * Crear un programa que reciba por teclado 3 notas, calcule la media y diga si la media sale
aprobada o no.
 */

public class Principal {

	public static void main(String[] args) {

		double nota1, nota2, nota3, media;
		int tres = 3;

		System.out.println("Este programa dice si aprueba o no\n");
		System.out.println("Introduzca la primera nota: ");
		nota1 = Leer.datoDouble();
		System.out.println("Introduzca la segunda nota: ");
		nota2 = Leer.datoDouble();
		System.out.println("Introduzca la tercera nota: ");
		nota3 = Leer.datoDouble();

		media = (nota1 + nota2 + nota3) / tres;

		if (media >= 5) {
			System.out.printf("Aprobado con media de: %.2f\n:D", media);
		} else {
			System.out.printf("No aprobado con media de: %.2f\n:c", media);
		}

	}

}
