package br.edu.fatecpg.sistemajava.view;
import br.edu.fatecpg.sistemajava.model.Loja;
//import java.util.Scanner;
 
   public class MainLoja{
   public static void main(String[] args) {
	
	Loja lojaDSM = new Loja(3);
	
	lojaDSM.setProduto(0, "Teclado", 100, 4);
	lojaDSM.setProduto(1, "Mouse", 50, 8);
	lojaDSM.setProduto(2, "Pastel", 12, 34);
	
	lojaDSM.getProdutos();
	System.out.println(lojaDSM.produtosDestaque());
	System.out.println(lojaDSM.valorTotalEstoque());
  }
}