package Package;

import java.util.Scanner;

public class Ejercicio {
	// mostrar diagonal principal
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int filas = 0, columnas = 0;
		boolean salir = true;
		String opcionSalida = "";

		do {
			pedirFilyCol: 
			while (true) {
				try {
					System.out.print("Introduce el numero de filas: ");
					filas = sc.nextInt();
					System.out.print("Introdcue el numero de columnas: ");
					columnas = sc.nextInt();
					break pedirFilyCol;

				} catch (Exception ex) {
					System.out.println();
					System.out.println("Error, los datos ingresados son incorrectos");
					System.out.println();
					sc.nextLine();

				}
			}

			// Creamos la matriz
			int[][] matriz = new int[filas][columnas];

			System.out.println();
			System.out.println("//////////////////////////");
			System.out.println();

			// Llenamos la matriz
			for(int i = 0; i < matriz.length; i++) {
				for(int j = 0; j < matriz[i].length; j++) {
					llenarMatriz:
					while(true) {
						try {
							System.out.print("Ingresa un valor para la posicion [" + i + "]" + "[" + j + "]: ");
							matriz[i][j] = sc.nextInt();
							break llenarMatriz;
							
						}catch(Exception ex) {
							System.out.println();
							System.out.println("Error, los datos ingresados son incorrectos");
							System.out.println();
							sc.nextLine();
						}
					}
				}
			}
			
			System.out.println();
			System.out.println("//////////////////////////");
			System.out.println();
			
			System.out.println("La matriz normal es: ");
			//Mostramos la matriz normal
			for(int i = 0; i < matriz.length; i++) {
				for(int j = 0; j < matriz[i].length; j++) {
					System.out.print("[" + matriz[i][j] + "]");
				}
				System.out.println();
			}
			
			System.out.println();
			System.out.println();
			System.out.println();
			
			
			System.out.println("La diagonal principal es: ");
			//Sacamos la diagonal principal
			for(int i = 0; i < matriz.length; i++) {
				for(int j = 0; j < matriz[i].length; j++) {
					if(i == j) {
						System.out.print("[" + matriz[i][j] + "]");
					}else {
						System.out.print("[ ]");
					}
				}
				System.out.println();
			}
			
			System.out.println();
			System.out.println("//////////////////////////");
			System.out.println();
			
			pedirSalida:
				while (true) {
					System.out.print("Quieres salir del programa? (si/no): ");
					opcionSalida = sc.next();
					if(!opcionSalida.equalsIgnoreCase("si") && !opcionSalida.equalsIgnoreCase("no")) {
						System.out.println();
						System.out.println("Error, la opcion solicitada no existe");
						System.out.println();
					}else {
						if(opcionSalida.equalsIgnoreCase("si")) {
							salir = false;
							break pedirSalida;
						}else {
							System.out.println();
							System.out.println("//////////////////////////");
							System.out.println();
							break pedirSalida;
						}
					}
					
				}

		} while (salir);
	}
}
