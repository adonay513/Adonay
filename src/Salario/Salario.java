package Salario;

import java.util.Scanner;

public class Salario {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		double dias, salarioFinal, precio_horas;
		int horas, semanas=4;
		Scanner sc = new Scanner(System.in);
		// pididendo datos al ususario
		System.out.println("Ingrese el precio por la hora ");
		precio_horas = sc.nextDouble();
		System.out.println("Ingrese el numero de horas que trabajas: ");
		horas = sc.nextInt();
		//calculando el salario 
		dias = (precio_horas * horas)*5;
		//calculando el salario final
		salarioFinal = dias *semanas;
				// mostrando el resultado
				System.out.println("El salario final es:"+ salarioFinal);

	}

}