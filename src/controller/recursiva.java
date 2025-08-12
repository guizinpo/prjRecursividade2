package controller;

public class recursiva {
	public recursiva() {
		super();
	}
	
	public int menorVetor(int[] vetor, int tamanho, int menor) {
		//condição de parada
		if(tamanho == 0) {
			return menor;
		}
		//passos
		else if(vetor[tamanho - 1] < menor) {
			menor = vetor[tamanho -1];
		}
		
		return menorVetor(vetor, tamanho - 1, menor);
	}
}