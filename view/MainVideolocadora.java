package br.edu.fatecpg.sistemajava.view;

import br.edu.fatecpg.sistemajava.model.Videolocadora;
import java.util.Scanner;

public class MainVideolocadora {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

       
        System.out.print("Quantos filmes deseja cadastrar? ");
        int qtd = sc.nextInt();
        sc.nextLine(); 

        Videolocadora cd = new Videolocadora(qtd);

        for (int i = 0; i < qtd; i++) {
            System.out.println("\nCadastro do filme " + (i + 1));
            System.out.print("Nome do filme: ");
            String nome = sc.nextLine();
            System.out.print("Preço da locação: ");
            double preco = sc.nextDouble();
            sc.nextLine();
            cd.setFilmes(i, nome, 0, preco); 
        }

        boolean continuar = true;

        while (continuar) {
            System.out.println("\n===== MENU VIDEOLOCADORA =====");
            System.out.println("1 - Ver filmes cadastrados");
            System.out.println("2 - Alugar filme");
            System.out.println("3 - Devolver filme");
            System.out.println("4 - Ver mais e menos alugados");
            System.out.println("5 - Ver faturamento total esperado");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            int opcao = sc.nextInt();
            sc.nextLine(); 

            switch (opcao) {
                case 1:
                    System.out.println("\nFilmes cadastrados:");
                    cd.getFilmes();
                    break;

                case 2:
                    System.out.print("Digite o número do filme para alugar (1 a " + qtd + "): ");
                    int iAlugar = sc.nextInt() - 1;
                    System.out.println(cd.alugarFilme(iAlugar));
                    break;

                case 3:
                    System.out.print("Digite o número do filme para devolver (1 a " + qtd + "): ");
                    int iDevolver = sc.nextInt() - 1;
                    sc.nextLine(); 
                    System.out.print("Digite o nome do filme: ");
                    String nomeDev = sc.nextLine();
                    System.out.print("Digite quantas vezes já foi alugado: ");
                    int vezesDev = sc.nextInt();
                    System.out.print("Digite o preço da locação: ");
                    double precoDev = sc.nextDouble();
                    sc.nextLine(); 
                    System.out.println(cd.devolverFilme(iDevolver, nomeDev, vezesDev, precoDev));
                    break;

                case 4:
                    System.out.println(cd.maisAlugado());
                    break;

                case 5:
                    cd.faturamentoTotalEsperado();
                    break;

                case 0:
                    continuar = false;
                    System.out.println("Saindo do sistema...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        }

        sc.close();
    }
}
