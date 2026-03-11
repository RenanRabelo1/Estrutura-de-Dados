package FILA_LISTA_PILHA;

// Implementação de Lista Duplamente Encadeada
public class Tres_ListaDuplamenteEncadeada {

    // Classe interna que representa o nó
    private static class No {

        int valor;      // Dado armazenado
        No prox;        // Referência para o próximo nó
        No ant;         // Referência para o nó anterior

        // Construtor do nó
        No(int valor) {
            this.valor = valor;
        }
    }

    private No inicio;   // Referência para o primeiro nó
    private int tamanho; // Quantidade de elementos

    // Insere no final da lista
    public void inserir(int valor) {

        // Cria novo nó
        No novo = new No(valor);

        // Se lista estiver vazia
        if (inicio == null) {
            inicio = novo;
        } else {

            No atual = inicio;

            // Percorre até o último nó
            while (atual.prox != null)
                atual = atual.prox;

            // Ajusta os ponteiros
            atual.prox = novo;   // Último aponta para novo
            novo.ant = atual;    // Novo aponta para o anterior
        }

        tamanho++;
    }

    // Remove um elemento
    public boolean remover(int valor) {

        No atual = inicio;

        // Procura o elemento
        while (atual != null && atual.valor != valor)
            atual = atual.prox;

        if (atual == null)
            return false;

        // Ajusta ponteiro do anterior
        if (atual.ant != null)
            atual.ant.prox = atual.prox;
        else
            inicio = atual.prox; // Se for o primeiro

        // Ajusta ponteiro do próximo
        if (atual.prox != null)
            atual.prox.ant = atual.ant;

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

    // Retorna tamanho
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

        Tres_ListaDuplamenteEncadeada lista = new Tres_ListaDuplamenteEncadeada();

        lista.inserir(10);
        lista.inserir(20);
        lista.inserir(30);

        System.out.print("Lista Dupla: ");
        lista.imprimir();

        lista.remover(20);

        System.out.print("Após remover 20: ");
        lista.imprimir();

        System.out.println("Buscar 10: " + lista.buscar(10));
        System.out.println("Tamanho: " + lista.tamanho());
    }
}
