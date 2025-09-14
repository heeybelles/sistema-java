package br.edu.fatecpg.sistemajava.model;

public class Biblioteca {
    private String[] livros;
    private boolean[] disponiveis;
    private int[] diasAtraso;
    private double[] multaporDia;
    private int qtd;

    public Biblioteca(int qtd) {
        this.qtd = qtd;
        livros = new String[qtd];
        disponiveis = new boolean[qtd];
        diasAtraso = new int[qtd];
        multaporDia = new double[qtd];

        for (int i = 0; i < qtd; i++) {
            disponiveis[i] = true;
        }
    }

    public void setLivro(int i, String nome, double multaPorDia) {
        livros[i] = nome;
        multaporDia[i] = multaPorDia;
    }

    public void getLivros() {
        System.out.println("Livros cadastrados:");
        for (int i = 0; i < qtd; i++) {
            System.out.println((i + 1) + " - " + livros[i] +
                " | Disponível: " + disponiveis[i] +
                " | Dias de atraso: " + diasAtraso[i] +
                " | Multa/dia: R$ " + multaporDia[i]);
        }
    }

    public String emprestarLivro(int i) {
        if (i < 0 || i >= qtd) {
            return "Livro inválido!";
        }
        if (!disponiveis[i]) {
            return "Livro não disponível no momento!";
        }
        disponiveis[i] = false;
        return "Livro \"" + livros[i] + "\" emprestado!";
    }

    public String devolverLivro(int i, int diasDeAtraso) {
        if (i < 0 || i >= qtd) {
            return "Livro inválido!";
        }
        disponiveis[i] = true;
        diasAtraso[i] += diasDeAtraso;
        return "Livro \"" + livros[i] + "\" devolvido com " + diasDeAtraso + " dias de atraso!";
    }

    public void multaAcumulada() {
        double total = 0;
        for (int i = 0; i < qtd; i++) {
            total += diasAtraso[i] * multaporDia[i];
        }
        System.out.println("Multa acumulada total: R$ " + total);
    }

    public void mediaDiasAtraso() {
        int soma = 0;
        int cont = 0;
        for (int i = 0; i < qtd; i++) {
            if (diasAtraso[i] > 0) {
                soma += diasAtraso[i];
                cont++;
            }
        }
        if (cont == 0) {
            System.out.println("Nenhum livro devolvido com atraso.");
        } else {
            System.out.println("Média de dias de atraso: " + ((double) soma / cont));
        }
    }
}
