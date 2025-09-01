
//2.
//Parte 1: Crear un array y llenarlo con números del usuario (1 punto)
//	Escribe una función crearArray que:
//		Pida al usuario el tamaño del array (entre 1 y 100).	
//		Llene el array con números introducidos por el usuario.	
//		Devuelva el array.
//
//3.
//Parte 2: Mostrar el array (1 punto)
//	Escribe una función mostrarArray que reciba un array lo recorra y lo imprima.
//
//4.
//Parte 3: Calcular el promedio de los números (1 punto)
//	Escribe una función calcularPromedio que:
//		Reciba un array.	
//		Calcule y devuelva el promedio de los números.
//
//5.
//Parte 4: Encontrar el número máximo y mínimo (1 punto)
//	Escribe una función encontrarExtremos que:
//		Reciba un array.	
//		Encuentre y devuelva el valor máximo y el mínimo.
//
//6.
//Parte 5: Filtrar números mayores que el promedio (1 punto)
//	Escribe una función filtrarMayoresQuePromedio que:	
//		Reciba un array y el promedio calculado.	
//		Devuelva un nuevo array con los números mayores que el promedio.

package parteCodigo;

import java.util.Arrays;
import java.util.Scanner;

public class UtilidadesExamen {

	public static int[] crearArray(Scanner scan) {
		
		int tamanoArray = 0;
		int []array = null;
		
		System.out.println("Introduce el tamaño del array (1 - 100): ");
		
		tamanoArray = scan.nextInt();
		
		if(tamanoArray>0 && tamanoArray<=100) {
			
			array = new int[tamanoArray];
			
			for(int i=0; i < tamanoArray; i++) {
				System.out.println("Introduce el numero " + (i + 1) + ": ");
				array[i] = scan.nextInt();
			}
			
		} else {
			System.out.println("Tamaño invalido");
			array = new int[0];
		}
		
		return array;
		
	}
	
	public static void mostrarArray(int[] array) {
		System.out.print("[" + "\t");
		for (int numero : array) {
			System.out.print(numero + "\t");
		}
		System.out.println("]");
	}
	
	public static double calcularPromedio(int[] array) {
		int suma = 0;
		for (int numero: array) {
			suma += numero;
		}
		
		double promedio =  (double) suma / array.length;
		System.out.println(promedio);
		return promedio;
	}
	
	public static int[] encontrarExtremos(int[]array) {
		int minimo = array[0];
		int maximo = array[0];
		for(int numero:array) {
			if (numero < minimo) {
				minimo = numero;
			}
			if(numero > maximo) {
				maximo = numero;
			}
		}
		int[] extremos = {minimo,maximo};
		System.out.println(Arrays.toString(extremos));
		return extremos;
	}
	
	public static int[] filtrarMayoresQuePromedio(int[] array, double promedio) {
		int contador = 0;
		for (int numero: array) {
			if (numero > promedio) {
				contador++;
			}
		}
		
		int[]mayores = new int[contador];
		
		// Rellenar el array con los mayores que el promedio
		int index = 0;
		for (int numero: array) {
			if (numero>promedio) {
				mayores[index] = numero;
				index++;
			}
		}
		System.out.println(Arrays.toString(mayores));
		return mayores;
	}
	
	

}
