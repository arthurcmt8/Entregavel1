function quicksort(lista) {
	if (lista.length <= 1) {
		return lista;
	}

	const pivo = lista[lista.length - 1];
	const menores = [];
	const maiores = [];

	for (let indice = 0; indice < lista.length - 1; indice++) {
		if (lista[indice] < pivo) {
			menores[menores.length] = lista[indice];
		} else {
			maiores[maiores.length] = lista[indice];
		}
	}

	return [...quicksort(menores), pivo, ...quicksort(maiores)];
}

const numeros = [8, 3, 1, 7, 4, 2];

console.log(quicksort(numeros));
