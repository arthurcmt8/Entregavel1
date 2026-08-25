public class Fibonacci {
	public static int fibonacci(int n) {
		int anterior = 0;
		int atual = 1;

		for (int i = 0; i < n; i++) {
			int proximo = anterior + atual;
			anterior = atual;
			atual = proximo;
		}

		return anterior;
	}

	public static void main(String[] args) {
		int n = 7;
		System.out.println(fibonacci(n));
	}
}
