function fibonacci(numero) {
	let anterior = 0;
	let atual = 1;

	for (let i = 0; i < numero; i++) {
		[anterior, atual] = [atual, anterior + atual];
	}

	return anterior;
}

const numero = 10;
console.log(fibonacci(numero));

