public class Ordenação {
	public static void quicksort(int[] numeros, int inicio, int fim) {
		if (inicio >= fim) {
			return;
		}

		int pivo = numeros[fim];
		int posicao = inicio;

		for (int i = inicio; i < fim; i++) {
			if (numeros[i] < pivo) {
				int auxiliar = numeros[i];
				numeros[i] = numeros[posicao];
				numeros[posicao] = auxiliar;
				posicao++;
			}
		}

		int auxiliar = numeros[posicao];
		numeros[posicao] = numeros[fim];
		numeros[fim] = auxiliar;

		quicksort(numeros, inicio, posicao - 1);
		quicksort(numeros, posicao + 1, fim);
	}

	public static void main(String[] args) {
		int[] numeros = {8, 3, 1, 7, 4, 2};
		quicksort(numeros, 0, numeros.length - 1);

		for (int numero : numeros) {
			System.out.print(numero + " ");
		}
	}
}
