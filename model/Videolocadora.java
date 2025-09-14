package br.edu.fatecpg.sistemajava.model;

public class Videolocadora {
    private String[] filmes;
    private int[] vezesAlugado;
    private double[] precosLocacao;
    private int qtd;

    public Videolocadora(int qtd) {
        this.qtd = qtd;
        filmes = new String[qtd];
        vezesAlugado = new int[qtd];
        precosLocacao = new double[qtd]; 
    }

    public void getFilmes() {
        for (int c = 0; c < qtd; c++) {
            System.out.println("Filme: " + this.filmes[c] + "\n" +
                "Vezes Alugado: " + this.vezesAlugado[c] + "\n" +
                "Preço: " + this.precosLocacao[c] + "\n");
        }
    }

    
    public void setFilmes(int i, String f, int q, double p) {
        this.filmes[i] = f;
        this.vezesAlugado[i] = q;
        this.precosLocacao[i] = p;
    }

    public void faturamentoTotalEsperado() {
        double valor = 0;
        for (int c = 0; c < qtd; c++) {
        	valor += this.precosLocacao[c];
        }
        System.out.println("Faturamento Total Esperado: R$ " + valor);
    }

    public String maisAlugado() {
        int menos = Integer.MAX_VALUE, mais = Integer.MIN_VALUE;
        String filmeMais = "", filmeMenos = "";

        for (int c = 0; c < qtd; c++) {
            if (this.vezesAlugado[c] < menos) {
                menos = this.vezesAlugado[c];
                filmeMenos = this.filmes[c];
            }
            if (this.vezesAlugado[c] > mais) {
                mais = this.vezesAlugado[c];
                filmeMais = this.filmes[c];
            }
        }

        return "Mais Alugado: " + filmeMais + " (" + mais + " vezes)\n" +
               "Menos Alugado: " + filmeMenos + " (" + menos + " vezes)\n";
    }

    public String alugarFilme(int i) {
        if (i < 0 || i >= qtd) {
            return "Filme inválido!";
        }
        this.vezesAlugado[i]++; 
        return "Você alugou: " + this.filmes[i];
    }

    public String devolverFilme(int i, String f, int v, double p) {
        if (i < 0 || i >= qtd) {
            return "Filme inválido!";
        }
        this.filmes[i] = f;
        this.vezesAlugado[i] = v;
        this.precosLocacao[i] = p;
        return "Obrigado pela devolução!";
    }
}
