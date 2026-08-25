public class Somatorio {
	public static int somar(int[] numeros) {
		int soma = 0;

		for (int numero : numeros) {
			soma += numero;
		}

		return soma;
	}

	public static void main(String[] args) {
		int[] numeros = {1, 2, 3, 4, 5};
		System.out.println(somar(numeros));
	}
}
