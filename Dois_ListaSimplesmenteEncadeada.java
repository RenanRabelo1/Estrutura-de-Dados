package FILA_LISTA_PILHA;

// Implementação de Lista Simplesmente Encadeada
public class Dois_ListaSimplesmenteEncadeada {

    // Classe interna que representa o nó
    private static class No {

        int valor;   // Dado armazenado
        No prox;     // Referência para o próximo nó

        // Construtor do nó
        No(int valor) {
            this.valor = valor;
        }
    }

    private No inicio;   // Referência para o primeiro nó
    private int tamanho; // Quantidade de elementos

    // Insere no início da lista
    public void inserir(int valor) {

        // Cria novo nó
        No novo = new No(valor);

        // Novo nó aponta para o antigo primeiro
        novo.prox = inicio;

        // Atualiza o início da lista
        inicio = novo;

        tamanho++;
    }

    // Remove um elemento da lista
    public boolean remover(int valor) {

        No atual = inicio;
        No anterior = null;

        // Percorre até encontrar o valor
        while (atual != null && atual.valor != valor) {
            anterior = atual;
            atual = atual.prox;
        }

        if (atual == null)
            return false;

        // Se for o primeiro nó
        if (anterior == null)
            inicio = atual.prox;
        else
            anterior.prox = atual.prox;

        tamanho--;
        return true;
    }

    // Busca elemento
    public boolean buscar(int valor) {

        No atual = inicio;

        while (atual != null) {

            if (atual.valor == valor)
                return true;

            atual = atual.prox;
        }

        return false;
    }

    // Retorna quantidade
    public int tamanho() {
        return tamanho;
    }

    // Verifica se está vazia
    public boolean estaVazia() {
        return tamanho == 0;
    }

    // Imprime lista
    public void imprimir() {

        No atual = inicio;

        while (atual != null) {
            System.out.print(atual.valor + " ");
            atual = atual.prox;
        }

        System.out.println();
    }

    // Método principal
    public static void main(String[] args) {

        Dois_ListaSimplesmenteEncadeada lista = new Dois_ListaSimplesmenteEncadeada();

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
