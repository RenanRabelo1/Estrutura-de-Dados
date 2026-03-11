package FILA_LISTA_PILHA;

// Lista Simplesmente Encadeada Circular
public class Seis_ListaCircular {

    private static class No {
        int valor;
        No prox;

        No(int valor) {
            this.valor = valor;
        }
    }

    private No ultimo;   // Guarda referência do último nó
    private int tamanho;

    // Insere no final
    public void inserir(int valor) {

        No novo = new No(valor);

        // Se lista vazia
        if (ultimo == null) {

            ultimo = novo;

            // Aponta para ele mesmo (circular)
            ultimo.prox = ultimo;

        } else {

            // Novo aponta para o primeiro
            novo.prox = ultimo.prox;

            // Último aponta para novo
            ultimo.prox = novo;

            // Atualiza último
            ultimo = novo;
        }

        tamanho++;
    }

    public void imprimir() {

        if (ultimo == null)
            return;

        No atual = ultimo.prox; // Começa do primeiro

        do {
            System.out.print(atual.valor + " ");
            atual = atual.prox;
        } while (atual != ultimo.prox);

        System.out.println();
    }

    public static void main(String[] args) {

        Seis_ListaCircular lista = new Seis_ListaCircular();

        lista.inserir(10);
        lista.inserir(20);
        lista.inserir(30);

        System.out.print("Lista Circular: ");
        lista.imprimir();
    }
}
