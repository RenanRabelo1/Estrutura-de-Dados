package FILA_LISTA_PILHA;

// Implementação de uma Lista Estática usando vetor
public class Um_ListaEstatica {

    // Vetor que armazena os elementos
    private int[] dados;

    // Controla a quantidade de elementos inseridos
    private int tamanho;

    // Construtor recebe a capacidade máxima da lista
    public Um_ListaEstatica(int capacidade) {

        // Aloca memória fixa para o vetor
        dados = new int[capacidade];

        // Inicialmente a lista está vazia
        tamanho = 0;
    }

    // Insere um elemento no final da lista
    public boolean inserir(int valor) {

        // Verifica se a lista está cheia
        if (tamanho == dados.length) {
            System.out.println("Lista cheia!");
            return false;
        }

        // Insere o valor na próxima posição disponível
        dados[tamanho] = valor;

        // Incrementa o contador de elementos
        tamanho++;

        return true;
    }

    // Remove um elemento da lista
    public boolean remover(int valor) {

        // Percorre a lista procurando o valor
        for (int i = 0; i < tamanho; i++) {

            if (dados[i] == valor) {

                // Desloca os elementos à esquerda
                for (int j = i; j < tamanho - 1; j++) {
                    dados[j] = dados[j + 1];
                }

                // Diminui o tamanho
                tamanho--;

                return true;
            }
        }

        return false; // Não encontrado
    }

    // Busca um valor na lista
    public boolean buscar(int valor) {

        for (int i = 0; i < tamanho; i++) {
            if (dados[i] == valor){
                return true;
            }

        }

        return false;
    }

    // Retorna a quantidade de elementos
    public int tamanho() {
        return tamanho;
    }

    // Verifica se a lista está vazia
    public boolean estaVazia() {
        return tamanho == 0;
    }

    // Imprime os elementos da lista
    public void imprimir() {

        for (int i = 0; i < tamanho; i++)
            System.out.print(dados[i] + " ");

        System.out.println();
    }

    // Método principal para teste
    public static void main(String[] args) {

        // Cria lista com capacidade 5
        Um_ListaEstatica lista = new Um_ListaEstatica(5);

        // Inserindo elementos
        lista.inserir(10);
        lista.inserir(20);
        lista.inserir(30);

        System.out.print("Lista: ");
        lista.imprimir();

        System.out.println("Buscar 20: " + lista.buscar(20));

        lista.remover(20);

        System.out.print("Após remover 20: ");
        lista.imprimir();

        System.out.println("Tamanho: " + lista.tamanho());
        System.out.println("Está vazia? " + lista.estaVazia());
    }
}

