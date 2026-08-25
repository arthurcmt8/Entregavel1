public class NumeroPrimo {
	public static void ehPrimo(int n) {
		if (n < 2) {
			System.out.println("Não é primo");
			return;
		}

		for (int divisor = 2; divisor < n; divisor++) {
			if (n % divisor == 0) {
				System.out.println("Não é primo");
				return;
			}
		}

		System.out.println("É primo");
	}

	public static void main(String[] args) {
		int n = 5;
		ehPrimo(n);
	}
}
