package FILA_LISTA_PILHA;

//Ideia:
//Inserção rápida (O(1))
//Remoção lenta (O(n)) → precisa procurar maior prioridade

// Fila de Prioridade NÃO ordenada
public class Onze_FilaPrioridadeNaoOrdenada {

    private int[] dados;  // Vetor para armazenar elementos
    private int tamanho;  // Quantidade de elementos

    // Construtor define capacidade máxima
    public Onze_FilaPrioridadeNaoOrdenada(int capacidade) {
        dados = new int[capacidade];
        tamanho = 0;
    }

    // Insere elemento (não mantém ordem)
    public boolean inserir(int valor) {

        // Verifica se está cheia
        if (tamanho == dados.length) {
            System.out.println("Fila cheia!");
            return false;
        }

        // Insere no final
        dados[tamanho] = valor;

        tamanho++;

        return true;
    }

    // Remove elemento de MAIOR prioridade (maior valor)
    public Integer remover() {

        if (estaVazia()) {
            System.out.println("Fila vazia!");
            return null;
        }

        // Assume que o maior é o primeiro
        int indiceMaior = 0;

        // Procura o maior valor
        for (int i = 1; i < tamanho; i++) {
            if (dados[i] > dados[indiceMaior])
                indiceMaior = i;
        }

        int valorRemovido = dados[indiceMaior];

        // Substitui pelo último elemento
        dados[indiceMaior] = dados[tamanho - 1];

        tamanho--;

        return valorRemovido;
    }

    public boolean estaVazia() {
        return tamanho == 0;
    }

    public void imprimir() {
        for (int i = 0; i < tamanho; i++)
            System.out.print(dados[i] + " ");
        System.out.println();
    }

    public static void main(String[] args) {

        Onze_FilaPrioridadeNaoOrdenada fila = new Onze_FilaPrioridadeNaoOrdenada(10);

        fila.inserir(30);
        fila.inserir(10);
        fila.inserir(50);
        fila.inserir(20);

        System.out.print("Fila: ");
        fila.imprimir();

        System.out.println("Removido (maior prioridade): " + fila.remover());

        fila.imprimir();
    }
}

