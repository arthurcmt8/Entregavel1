public class Contagem {
	public static int contar(int[] dados, int n) {
		int primeiro = dados[0];
		int menor = primeiro;
		int maior = n;

		if (primeiro > n) {
			menor = n;
			maior = primeiro;
		}

		int quantidade = 0;

		for (int dado : dados) {
			if (dado >= menor && dado <= maior) {
				quantidade++;
			}
		}

		return quantidade;
	}

	public static void main(String[] args) {
		int[] dados = {3, 1, 4, 8, 10, 6};
		int n = 8;
		System.out.println(contar(dados, n));
	}
}
