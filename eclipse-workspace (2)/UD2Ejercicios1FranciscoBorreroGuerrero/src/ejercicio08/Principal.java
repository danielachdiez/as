package ejercicio08;

import utilidades.Leer;

/*
 * Realizar un programa que simule un inicio de sesión leyendo por teclado el nombre del usuario
y la contraseña y comprobando si esos coinciden con unos guardados en unas variables
inicializadas por vosotros al comienzo del programa.
 */

public class Principal {

	public static void main(String[] args) {

		String userSi = "pepito", passwordSi = "contraseña123", user, password;

		System.out.println("***Inicia sesión***\n");
		System.out.println("Introduzca usuario: ");
		user = Leer.dato();

		System.out.println("Introduzca contraseña: ");
		password = Leer.dato();

		if (userSi.equals(user) && passwordSi.equals(password)) {
			System.out.println("\nBienvenido a su cuenta");

		} else {
			System.out.println("\nUsuario o contraseña erróneos");
		}

	}

}
