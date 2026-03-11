package FILA_LISTA_PILHA;
//Ideia:
//Inserção lenta (O(n))
//Remoção rápida (O(1))
//Mantemos o vetor sempre ordenado.


// Fila de Prioridade ORDENADA (crescente)
public class Doze_FilaPrioridadeOrdenada {

    private int[] dados;
    private int tamanho;

    public Doze_FilaPrioridadeOrdenada(int capacidade) {
        dados = new int[capacidade];
        tamanho = 0;
    }

    // Insere mantendo ordem crescente
    public boolean inserir(int valor) {

        if (tamanho == dados.length) {
            System.out.println("Fila cheia!");
            return false;
        }

        int i;

        // Desloca elementos maiores para direita
        for (i = tamanho - 1; i >= 0 && dados[i] > valor; i--) {
            dados[i + 1] = dados[i];
        }

        // Insere na posição correta
        dados[i + 1] = valor;

        tamanho++;

        return true;
    }

    // Remove maior prioridade (último elemento)
    public Integer remover() {

        if (estaVazia()) {
            System.out.println("Fila vazia!");
            return null;
        }

        tamanho--;

        return dados[tamanho];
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

        Doze_FilaPrioridadeOrdenada fila = new Doze_FilaPrioridadeOrdenada(10);

        fila.inserir(30);
        fila.inserir(10);
        fila.inserir(50);
        fila.inserir(20);

        System.out.print("Fila Ordenada: ");
        fila.imprimir();

        System.out.println("Removido (maior prioridade): " + fila.remover());

        fila.imprimir();
    }
}
