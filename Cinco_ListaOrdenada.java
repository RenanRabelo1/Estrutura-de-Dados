package FILA_LISTA_PILHA;

// Lista simplesmente encadeada ORDENADA (crescente)
public class Cinco_ListaOrdenada {

    private static class No {
        int valor;
        No prox;

        No(int valor) {
            this.valor = valor;
        }
    }

    private No inicio;
    private int tamanho;

    // Insere mantendo ordem crescente
    public void inserir(int valor) {

        No novo = new No(valor);

        // Caso lista vazia ou menor valor
        if (inicio == null || valor < inicio.valor) {

            novo.prox = inicio;
            inicio = novo;

        } else {

            No atual = inicio;

            // Procura posição correta
            while (atual.prox != null && atual.prox.valor < valor)
                atual = atual.prox;

            novo.prox = atual.prox;
            atual.prox = novo;
        }

        tamanho++;
    }

    public void imprimir() {

        No atual = inicio;

        while (atual != null) {
            System.out.print(atual.valor + " ");
            atual = atual.prox;
        }

        System.out.println();
    }

    public static void main(String[] args) {

        Cinco_ListaOrdenada lista = new Cinco_ListaOrdenada();

        lista.inserir(30);
        lista.inserir(10);
        lista.inserir(20);

        System.out.print("Lista Ordenada: ");
        lista.imprimir(); // Deve imprimir 10 20 30
    }
}
