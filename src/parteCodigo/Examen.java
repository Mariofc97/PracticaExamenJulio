//7.
//Parte 6: Crear el método main (3 puntos)
//
//Paso 1. Llamar al método crearArray() guardar el array que devuelve en una variable
//
//Paso 2. Llamar al método mostrarArray pasando el array obtenido
//
//Paso 3. Llamar al método calcularPromedio pasando el array obtenido y mostrar el resultado devuelto
//
//Paso 4. Llamar al método encontrarExtremos pasando el array obtenido y mostrar el resultado devuelto
//
//Paso 5. Llamar al método filtrarMayoresQuePromedio pasando el array obtenido y mostrar el resultado devuelto;

package parteCodigo;

import java.util.Scanner;

public class Examen {

	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		
		int array[] = UtilidadesExamen.crearArray(scan);
		
		System.out.println("Valores del array: ");
		UtilidadesExamen.mostrarArray(array);
		
		System.out.println("Promedio del array: ");
		double promedio = UtilidadesExamen.calcularPromedio(array);
		
		System.out.println("Minimo y maximo del array: ");
		UtilidadesExamen.encontrarExtremos(array);
		
		System.out.println("Numero mayores que el promedio en el array: ");
		UtilidadesExamen.filtrarMayoresQuePromedio(array,promedio);

	}

}
