package ejercicio05;

import utilidades.Leer;

/*
 * Realiza un programa que calcule la potencia de un número, dado este y su exponente sin
usar Math.pow ( ). Pueden ocurrir tres casos:
* El exponente sea positivo, imprime resultado en pantalla.
* El exponente sea 0, el resultado es 1.
* El exponente sea negativo, el resultado es 1/potencia con el exponente positivo.
 */

public class Principal {

	public static void main(String[] args) {

		double base, exp, resu;
		int uno = 1, cero = 0;

		System.out.println("Este programa calcula potencias\n");
		System.out.println("Introduzca la base: ");
		base = Leer.datoDouble();

		System.out.println("Introduzca el exponente: ");
		exp = Leer.datoDouble();

		if (exp >= uno) {
			resu = Math.pow(base, exp);
			System.out.printf("El resultado es: %.2f", resu);

		} else if (exp <= cero) {
			System.out.println("El resultado es: " + uno);

		} else {
			System.out.println("Número incorrecto");
		}

	}

}
