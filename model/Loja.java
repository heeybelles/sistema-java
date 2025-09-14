package br.edu.fatecpg.sistemajava.model;

public class Loja {
	private String[] nomesProdutos;
	private int[] quantidadeEstoque;
	private double[] precosProduto;
	private int qtd;
	 
	  public Loja(int qtd) {
		this.qtd=qtd;
		nomesProdutos = new String[qtd];
		quantidadeEstoque = new int [qtd];
		precosProduto = new double [qtd];
	}
	 
	 
	//Retorna todos os produtos
	  public void getProdutos() {
		  for(int c=0; c<qtd; c++) {
			  System.out.println("Nome Produto: " + this.nomesProdutos[c] + "\n" +
			   "Preço Produto: " + this.precosProduto[c] +"\n" +
			   "Quantidade Estoque: " + this.quantidadeEstoque[c] +"\n"
			   );
		  }  
	}
	  
	  public void setProduto(int i, String m, double p, int q) {
		  this.nomesProdutos[i] =m;
		  this.quantidadeEstoque[i] =q;
		  this.precosProduto[i] =p;
	  }
	  
	  
	  //Calcular produto mais caro emais barato
	   public String produtosDestaque() {
		  double precoMenor=Double.MAX_VALUE, precoMaior=0;
		  
		  for(int c=0; c<qtd; c++) {
			  if(this.precosProduto[c]>precoMaior) {
				  precoMaior = this.precosProduto[c];
			  }
			  
			  if(this.precosProduto[c]<precoMenor) {
				  precoMenor = this.precosProduto[c];  
			  }
		  }
		  return "O preço maior do produto é: "+ precoMaior + "\n"+
		         "O menor preço do produto é " + precoMenor;
	   }
	  
	   
	   // Calcular Valor Total de Estoque
	   public double valorTotalEstoque() {
		   double valorTotal=0;
		   
		   for(int c=0; c<qtd; c++) {
			   valorTotal+= this.precosProduto[c]*quantidadeEstoque[c];
		   }
		   return valorTotal;
	   }
	   
	   //Produto saiu da lista
	   public String comprarProduto() {
		   int i=0;
		   if(this.quantidadeEstoque[i-1]<=qtd) {
			   this.quantidadeEstoque[i-1] -= 0;
		   }
		   return "Obrigado pela compra";
	   }
	   
	   public String devolverProduto(int i,String n, double p, int qtd) {
		   this.nomesProdutos[i-1]= n;
		   this.precosProduto[i-1] = p;
		   this.quantidadeEstoque[i-1] = qtd;
		   return "Obrigado pela devolução!";
	   }
	  
}
