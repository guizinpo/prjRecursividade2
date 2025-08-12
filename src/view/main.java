package view;
import controller.recursiva;

public class main {
	public static void main(String args[]) {
		recursiva rec = new recursiva();
		
		int vetor[] = {3, 5, 8, 1, 2};
		int tamanho = vetor.length;
		
		int menorValor = rec.menorVetor(vetor, tamanho, vetor[vetor.length - 1]);
		System.out.println(menorValor);
	}
}
