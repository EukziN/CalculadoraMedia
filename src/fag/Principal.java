package fag;

import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {
		System.out.println("Bem vindo ao programa de calcular as medias");
		Scanner scan = new Scanner(System.in);
		for (int i = 1; i <= 3; i++) {
			System.out.println("Digite o nome do " + i + " aluno");
			String nome = scan.nextLine();
			double media = calcularMedia(scan);
			String aprovado = aprovacaoAluno(media);
			exibirResultado(aprovado, media, nome);

		}
	}

	public static double calcularMedia(Scanner scan) {
		double soma = 0;
		for (int i = 1; i <= 3; i++) {

			System.out.println("Digite a nota: " + i);
			double nota = scan.nextDouble();
			scan.nextLine();
			if (nota < 0 || nota > 10) {
				System.out.println("Nota invalida");
				i--;
			} else {
				soma += nota;
			}

		}
		double media = soma / 3;

		return media;
	}

	public static String aprovacaoAluno(double media) {
		if (media >= 7) {
			return "aprovado";
		} else {
			return "reprovado";
		}

	

	}

	public static void exibirResultado(String aprovado, double media, String nome) {
		System.out.println("O aluno: " + nome + " teve a media: " + media + " e está " + aprovado);
	}

}