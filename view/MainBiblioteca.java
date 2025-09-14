package br.edu.fatecpg.sistemajava.view;
import br.edu.fatecpg.sistemajava.model.Biblioteca;
import java.util.Scanner;

public class MainBiblioteca {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Quantos livros deseja cadastrar? ");
        int qtd = sc.nextInt();
        sc.nextLine();

        Biblioteca biblioteca = new Biblioteca(qtd);

        for (int i = 0; i < qtd; i++) {
            System.out.println("Cadastro do livro " + (i + 1));
            System.out.print("Nome do livro: ");
            String nome = sc.nextLine();
            System.out.print("Multa por dia: ");
            double multa = sc.nextDouble();
            sc.nextLine();
            biblioteca.setLivro(i, nome, multa);
        }

        boolean continuar = true;

        while (continuar) {
            System.out.println("\n===== MENU BIBLIOTECA =====");
            System.out.println("1 - Ver livros");
            System.out.println("2 - Emprestar livro");
            System.out.println("3 - Devolver livro");
            System.out.println("4 - Multa acumulada");
            System.out.println("5 - Média de dias de atraso");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            int opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    biblioteca.getLivros();
                    break;
                case 2:
                    System.out.print("Digite o número do livro para emprestar (1 a " + qtd + "): ");
                    int iEmprestar = sc.nextInt() - 1;
                    System.out.println(biblioteca.emprestarLivro(iEmprestar));
                    break;
                case 3:
                    System.out.print("Digite o número do livro para devolver (1 a " + qtd + "): ");
                    int iDevolver = sc.nextInt() - 1;
                    System.out.print("Digite os dias de atraso: ");
                    int dias = sc.nextInt();
                    sc.nextLine();
                    System.out.println(biblioteca.devolverLivro(iDevolver, dias));
                    break;
                case 4:
                    biblioteca.multaAcumulada();
                    break;
                case 5:
                    biblioteca.mediaDiasAtraso();
                    break;
                case 0:
                    continuar = false;
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        }

        sc.close();
    }
}
