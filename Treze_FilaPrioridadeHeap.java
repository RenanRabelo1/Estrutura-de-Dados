package FILA_LISTA_PILHA;
//Melhor solução geral:
//Inserção O(log n)
//Remoção O(log n)


// Fila de Prioridade usando Max-Heap
public class Treze_FilaPrioridadeHeap {

    private int[] heap;   // Vetor que representa a árvore heap
    private int tamanho;  // Quantidade de elementos

    public Treze_FilaPrioridadeHeap(int capacidade) {
        heap = new int[capacidade];
        tamanho = 0;
    }

    // Insere elemento no heap
    public boolean inserir(int valor) {

        if (tamanho == heap.length) {
            System.out.println("Heap cheio!");
            return false;
        }

        heap[tamanho] = valor; // Insere no final

        subir(tamanho); // Ajusta heap

        tamanho++;

        return true;
    }

    // Move elemento para cima
    private void subir(int indice) {

        int pai = (indice - 1) / 2;

        // Enquanto não for raiz e maior que o pai
        while (indice > 0 && heap[indice] > heap[pai]) {

            trocar(indice, pai);

            indice = pai;
            pai = (indice - 1) / 2;
        }
    }

    // Remove maior prioridade (raiz)
    public Integer remover() {

        if (estaVazia()) {
            System.out.println("Heap vazio!");
            return null;
        }

        int raiz = heap[0];

        heap[0] = heap[tamanho - 1];

        tamanho--;

        descer(0);

        return raiz;
    }

    // Move elemento para baixo
    private void descer(int indice) {

        int maior = indice;

        int esquerda = 2 * indice + 1;
        int direita = 2 * indice + 2;

        if (esquerda < tamanho && heap[esquerda] > heap[maior])
            maior = esquerda;

        if (direita < tamanho && heap[direita] > heap[maior])
            maior = direita;

        if (maior != indice) {
            trocar(indice, maior);
            descer(maior);
        }
    }

    // Troca dois elementos
    private void trocar(int i, int j) {
        int temp = heap[i];
        heap[i] = heap[j];
        heap[j] = temp;
    }

    public boolean estaVazia() {
        return tamanho == 0;
    }

    public void imprimir() {
        for (int i = 0; i < tamanho; i++)
            System.out.print(heap[i] + " ");
        System.out.println();
    }

    public static void main(String[] args) {

        Treze_FilaPrioridadeHeap heap = new Treze_FilaPrioridadeHeap(10);

        heap.inserir(30);
        heap.inserir(10);
        heap.inserir(50);
        heap.inserir(20);

        System.out.print("Heap: ");
        heap.imprimir();

        System.out.println("Removido (maior prioridade): " + heap.remover());

        heap.imprimir();
    }
}
