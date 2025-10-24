package ejercicio03;

import utilidades.Leer;

/*
 * Leer un número y mostrar por la salida estándar si dicho número es o no par.
 */

public class Principal {

	public static void main(String[] args) {

		int num, par = 2, resultado;

		System.out.println("Este programa te dice si un número es par o no\n");
		System.out.println("Introduzca el número: ");
		num = Leer.datoInt();

		resultado = num % par;

		if (resultado == 0) {
			System.out.println("El número es par");

		} else {
			System.out.println("El número es impar");
		}

	}

}
