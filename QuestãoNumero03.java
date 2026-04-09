package avaliação;

import java.util.Scanner;

public class QuestãoNumero03 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int vetor[] = { 10, 20, 30, 40, 50, 60, 70, 80, 90, 100 };

		System.out.println("De qual indice devemos iniciar o Vetor? (Limite Minimo 0)");
		int indiceInicial = sc.nextInt();
		
		while (indiceInicial < 0 || indiceInicial > vetor.length - 1) {
			System.out.println("Indice invalido, insira novamente: ");
			indiceInicial = sc.nextInt();
		}
		
		System.out.println("Até qual indice devemos percorrer o Vetor? (Limite Maximo " + (vetor.length - 1) + ")");
		int indiceFinal = sc.nextInt();
		
		while (indiceFinal > vetor.length-1 || indiceFinal < indiceInicial) {
			System.out.println("Indice invalido, insira novamente: ");
			indiceFinal = sc.nextInt();
		}
		
		for (int i = indiceInicial; i <= indiceFinal; i++) {
			System.out.print(vetor[i] + " ");
		}
		
	}

}
