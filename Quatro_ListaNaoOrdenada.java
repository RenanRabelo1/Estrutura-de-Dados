package FILA_LISTA_PILHA;

// Lista simplesmente encadeada NÃO ordenada
public class Quatro_ListaNaoOrdenada {

    private static class No {
        int valor;
        No prox;

        No(int valor) {
            this.valor = valor;
        }
    }

    private No inicio;
    private int tamanho;

    // Insere sempre no início (mais eficiente)
    public void inserir(int valor) {

        No novo = new No(valor);

        novo.prox = inicio;

        inicio = novo;

        tamanho++;
    }

    // Remove elemento
    public boolean remover(int valor) {

        No atual = inicio;
        No anterior = null;

        while (atual != null && atual.valor != valor) {
            anterior = atual;
            atual = atual.prox;
        }

        if (atual == null)
            return false;

        if (anterior == null)
            inicio = atual.prox;
        else
            anterior.prox = atual.prox;

        tamanho--;
        return true;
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

        Quatro_ListaNaoOrdenada lista = new Quatro_ListaNaoOrdenada();

        lista.inserir(50);
        lista.inserir(10);
        lista.inserir(30);

        System.out.print("Lista Não Ordenada: ");
        lista.imprimir();
    }
}
