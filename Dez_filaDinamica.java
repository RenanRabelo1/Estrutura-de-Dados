package FILA_LISTA_PILHA;

//Características:
//Alocação dinâmica
//Cresce conforme necessário
//Usa nós encadeados
//Não tem limite fixo


// Implementação de Fila Dinâmica usando lista encadeada
public class Dez_filaDinamica {

    // Classe interna que representa o nó
    private static class No {

        int valor;   // Dado armazenado
        No prox;     // Referência para próximo nó

        No(int valor) {
            this.valor = valor;
        }
    }

    private No inicio;   // Primeiro da fila
    private No fim;      // Último da fila
    private int tamanho; // Quantidade de elementos

    // Insere no final (enqueue)
    public void enfileirar(int valor) {

        No novo = new No(valor);  // Cria novo nó

        // Se fila vazia
        if (estaVazia()) {
            inicio = novo;
        } else {
            fim.prox = novo;  // Último aponta para novo
        }

        fim = novo;  // Atualiza referência do último

        tamanho++;
    }

    // Remove do início (dequeue)
    public Integer desenfileirar() {

        if (estaVazia()) {
            System.out.println("Fila vazia!");
            return null;
        }

        int valor = inicio.valor;  // Guarda valor removido

        inicio = inicio.prox;  // Avança início

        // Se ficou vazia após remoção
        if (inicio == null)
            fim = null;

        tamanho--;

        return valor;
    }

    // Retorna frente sem remover
    public Integer frente() {

        if (estaVazia())
            return null;

        return inicio.valor;
    }

    // Verifica se está vazia
    public boolean estaVazia() {
        return tamanho == 0;
    }

    // Retorna quantidade
    public int tamanho() {
        return tamanho;
    }

    // Imprime fila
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

        Dez_filaDinamica fila = new Dez_filaDinamica();

        fila.enfileirar(10);
        fila.enfileirar(20);
        fila.enfileirar(30);

        System.out.print("Fila Dinâmica: ");
        fila.imprimir();

        System.out.println("Removido: " + fila.desenfileirar());

        System.out.print("Após remoção: ");
        fila.imprimir();

        System.out.println("Frente: " + fila.frente());
        System.out.println("Tamanho: " + fila.tamanho());
    }
}

