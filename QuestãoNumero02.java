package avaliação;

import java.text.DecimalFormat;
import java.util.Scanner;

public class QuestãoNumero02 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		DecimalFormat df = new DecimalFormat("0.00");

		System.out.println("Informe o nome do Vendedor:");
		String nomeVendedor = sc.next();

		System.out.println("Iforme o valor total de vendas no mês (em reais):");
		double totalVendas = sc.nextDouble();

		double comissao = totalVendas * 0.17;
		double salario = totalVendas + comissao;

		System.out.println("Vendedor: " + nomeVendedor);
		System.out.println("Total de vendas R$" + df.format(totalVendas));
		System.out.println("Salário R$" + df.format(salario) + " com o acrecimo de R$" + df.format(comissao)
				+ " de comissão (17%)");

		System.out.println();

		System.out.println("Deseja digitar os dados de mais um vendedor? (s/n)");
		char decisao = sc.next().charAt(0);

		decisao = Character.toLowerCase(decisao);

		while (decisao != 's' && decisao != 'n') {
			System.out.println("Valor invalido!!!\nDigite Novamente:");
			decisao = sc.next().charAt(0);

			decisao = Character.toLowerCase(decisao);
		}

		while (decisao == 's') {

			System.out.println("Informe o nome do Vendedor:");
			nomeVendedor = sc.next();

			System.out.println("Iforme o valor total de vendas no mês (em reais):");
			totalVendas = sc.nextDouble();

			comissao = totalVendas * 0.17;
			salario = totalVendas + comissao;

			System.out.println("Vendedor: " + nomeVendedor);
			System.out.println("Total de vendas R$" + df.format(totalVendas));
			System.out.println("Salário R$" + df.format(salario) + " com o acrecimo de R$" + df.format(comissao) + " de comissão (17%)");

			System.out.println();

			System.out.println("Deseja digitar os dados de mais um vendedor? (s/n)");
			decisao = sc.next().charAt(0);

			decisao = Character.toLowerCase(decisao);

		}

		if (decisao != 'n') {
			System.out.println("Opção Invalida ! ! ! \n\nEncerrando Sistema . . .");
		} else {
			System.out.println("Ok, Encerrando Sistema . . .");
		}


	}

}
