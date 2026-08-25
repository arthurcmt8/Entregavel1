function contar(dados, n) {
	let inicio = dados[0];
	let fim = n;

	if (inicio > fim) {
		inicio = n;
		fim = dados[0];
	}

	let quantidade = 0;

	for (let indice = 0; indice < dados.length; indice++) {
		if (dados[indice] >= inicio && dados[indice] <= fim) {
			quantidade++;
		}
	}

	return quantidade;
}

const dados = [3, 1, 4, 8, 10, 6];
const n = 8;

console.log(contar(dados, n));
