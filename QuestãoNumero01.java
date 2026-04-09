package avaliação;

import java.util.Scanner;

public class QuestãoNumero01 {

	public static void main(String[] args) {

		// Equilátero: três lados iguais
		// Isósceles: dois lados iguais
		// Escaleno: três lados diferentes

		Scanner sc = new Scanner(System.in);

		System.out.println("Informe o Primeiro lado do triangulo");
		int ladoUm = sc.nextInt();

		System.out.println("Informe o Segundo lado do triangulo");
		int ladoDois = sc.nextInt();

		System.out.println("Informe o Terceiro lado do triangulo");
		int ladoTres = sc.nextInt();

		if (ladoUm == ladoDois && ladoUm == ladoTres) {
			System.out.println("Triângulo Equilátero (" + ladoUm + ", " + ladoDois + ", " + ladoTres + ")");
		} else if (ladoUm == ladoDois || ladoUm == ladoTres || ladoDois == ladoTres) {
			System.out.println("Triângulo Isóceles (" + ladoUm + ", " + ladoDois + ", " + ladoTres + ")");
		} else {
			System.out.println("Triângulo Escaleno (" + ladoUm + ", " + ladoDois + ", " + ladoTres + ")");
		}

	}

}
