package avaliação;

import java.text.DecimalFormat;
import java.util.Scanner;

public class QuestãoNumero04 {

	public static void main(String[] args) {

		// a) A média diária de um dia da semana específico. O usuário entrará com o dia
		// da semana por extenso, por exemplo “Domingo”, então você deve pesquisar na
		// linha correspondente.
		// b) A média da hora de todos os dias da semana. O usuário entrará com a hora,
		// por exemplo 15, então você deve pesquisar na coluna correspondente.
		// c) Qual dia da semana teve a maior amplitude térmica.

		Scanner sc = new Scanner(System.in);
		DecimalFormat df = new DecimalFormat("0.00");

		double matriz[][] = {
				{ 21.7, 21.5, 21.3, 21.2, 21.4, 21.9, 22.5, 23.0, 23.6, 24.1, 24.5, 24.8, 25.0, 24.9, 24.7, 24.5, 24.2,
						24.0, 23.7, 23.4, 23.0, 22.7, 22.4, 22.1 },
				{ 21.8, 21.6, 21.5, 21.7, 22.1, 22.8, 23.5, 24.3, 25.0, 26.0, 27.0, 28.0, 29.0, 29.5, 29.2, 28.8, 28.0,
						27.0, 26.0, 25.2, 24.5, 24.0, 23.5, 22.8 },
				{ 20.7, 20.5, 20.3, 20.2, 20.5, 21.0, 21.8, 22.5, 23.2, 24.0, 24.8, 25.5, 26.0, 26.5, 27.0, 27.5, 28.0,
						28.2, 28.0, 27.8, 27.5, 27.0, 26.5, 26.0 },
				{ 20.2, 20.0, 19.8, 19.7, 20.0, 20.5, 21.2, 22.0, 22.8, 23.5, 24.2, 25.0, 25.8, 26.5, 27.0, 27.5, 27.8,
						28.0, 27.8, 27.5, 27.0, 26.5, 26.0, 25.5 },
				{ 19.8, 19.6, 19.5, 19.4, 19.7, 20.2, 20.8, 21.5, 22.2, 23.0, 23.8, 24.5, 25.2, 26.0, 26.5, 27.0, 27.3,
						27.5, 27.2, 26.8, 26.3, 25.8, 25.2, 24.5 },
				{ 19.5, 19.3, 19.2, 19.4, 20.0, 21.0, 22.5, 24.0, 25.5, 27.0, 28.2, 29.0, 29.5, 29.8, 29.5, 29.0, 28.5,
						28.0, 27.5, 27.0, 26.5, 26.0, 25.5, 25.0 },
				{ 19.2, 19.0, 18.8, 18.7, 19.0, 19.5, 20.2, 21.0, 21.8, 22.5, 23.2, 24.0, 24.8, 25.5, 26.0, 26.5, 27.0,
						27.2, 27.0, 26.7, 26.3, 25.8, 25.2, 24.5 } };

		System.out.println("Questão A");
		System.out.println("Informe o dia da Semana que você deseja saber a média da temperatura");
		System.out.println("\nDomingo (1)\nSegunda (2)\nTerça (3)\nQuarta (4)\nQuinta (5)\nSexta (6)\nSabado (7)");
		System.out.println("\nSelecione o dia com o número dele, conforme a numeração de cada um:");
		int dia = sc.nextInt();
		double mediaDiaTemp = 0;
		int contadorDias = 0;

		while (dia < 1 || dia > 7) {
			System.out.println("Dia não encontrado, selecione novamente ! ! !");
			System.out.println("Dia: ");
			dia = sc.nextInt();
		}

		for (int i = dia - 1; i == dia - 1; i++) {
			for (int j = 0; j < matriz[i].length; j++) {
				// System.out.print(matriz[i][j] + " ");
				mediaDiaTemp += matriz[i][j];
				contadorDias++;
			}
			System.out.println();
		}

		mediaDiaTemp = mediaDiaTemp / contadorDias;
		System.out.println("Média do dia: " + df.format(mediaDiaTemp) + "°C");

		System.out.println("\nQuestão B");
		System.out.println("Qual o horario que deseja saber a média da temperatura da semana? (das 0h até as 23h)");
		int horaDia = sc.nextInt();

		while (horaDia < 0 || horaDia > 23) {
			System.out.println("Horario invalido ! ! !\nSelecione um Novo Horario:");
			horaDia = sc.nextInt();
		}

		double soma = 0;

		for (int i = 0; i < matriz.length; i++) {
			System.out.print(matriz[i][horaDia] + " ");
			soma += matriz[i][horaDia];
		}

		double media = soma / matriz.length;

		System.out.println("Média da hora " + horaDia + ": " + df.format(media) + "°C\n");

		System.out.println("Questão C");

		double maiorAmplitude = 0;
		int diaMaior = 0;

		for (int i = 0; i < matriz.length; i++) {

			double maior = matriz[i][0];
			double menor = matriz[i][0];

			for (int j = 0; j < matriz[i].length; j++) {

				if (matriz[i][j] > maior) {
					maior = matriz[i][j];
				}

				if (matriz[i][j] < menor) {
					menor = matriz[i][j];
				}
			}

			double amplitude = maior - menor;

			if (amplitude > maiorAmplitude) {
				maiorAmplitude = amplitude;
				diaMaior = i;
			}

		}
		
		 String[] dias = {
		    	    "Domingo", "Segunda", "Terça",
		    	    "Quarta", "Quinta", "Sexta", "Sábado"
		    	};

		    	System.out.println("Dia com maior amplitude térmica: " + dias[diaMaior]);
		    	System.out.println("Amplitude: " + df.format(maiorAmplitude) + "°C");
		
	}
}
