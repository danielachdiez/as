package ejercicio17;

import utilidades.Leer;

/*
 * Se desea realizar un programa que gestione las notas de un alumno del centro. Para ello, se
necesita leer las notas de las 6 asignaturas de un solo alumno y mostrar por pantalla al final,
la nota media y el número de suspensos que tiene. No usar una variable para cada nota, ni es
necesario mostrar las notas de cada asignatura, solo la media y el número de suspensos.
 */

public class Principal {

	public static void main(String[] args) {

		double notas, todasNotas = 0, media;
		int tope = 6, susp = 0;

		System.out.println("Este programa calcula notas medias\n");

		for (int i = 0; i < tope; i++) {

			System.out.printf("Introduzca la %dº nota: ", i + 1);
			notas = Leer.datoDouble();

			todasNotas += notas;
			if (notas < 5) {
				susp++;
			}
		}
		media = todasNotas / (tope);

		System.out.printf("La media de las notas es: %.2f", media);
		System.out.println("\nHa suspendido: " + susp);
	}

}
