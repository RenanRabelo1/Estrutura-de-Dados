package FILA_LISTA_PILHA;
//Características:
//Usa vetor (memória fixa)
//Controle por índices inicio e fim
//Pode implementar como circular (melhor versão)


// Implementação de Fila Estática usando vetor circular
public class Nove_FilaEstatica {

    private int[] dados;    // Vetor que armazena os elementos
    private int inicio;     // Índice do início da fila
    private int fim;        // Índice do final da fila
    private int tamanho;    // Quantidade atual de elementos

    // Construtor recebe a capacidade máxima da fila
    public Nove_FilaEstatica(int capacidade) {

        dados = new int[capacidade];  // Aloca memória fixa

        inicio = 0;   // Inicializa início
        fim = 0;      // Inicializa fim
        tamanho = 0;  // Fila começa vazia
    }

    // Insere elemento no final da fila (enqueue)
    public boolean enfileirar(int valor) {

        // Verifica se a fila está cheia
        if (tamanho == dados.length) {
            System.out.println("Fila cheia!");
            return false;
        }

        dados[fim] = valor;  // Insere no índice fim

        // Atualiza o índice fim circularmente
        fim = (fim + 1) % dados.length;

        tamanho++;  // Incrementa quantidade

        return true;
    }

    // Remove elemento do início (dequeue)
    public Integer desenfileirar() {

        // Verifica se está vazia
        if (estaVazia()) {
            System.out.println("Fila vazia!");
            return null;
        }

        int valor = dados[inicio]; // Guarda valor removido

        // Atualiza início circularmente
        inicio = (inicio + 1) % dados.length;

        tamanho--;  // Decrementa quantidade

        return valor;
    }

    // Retorna elemento do início sem remover
    public Integer frente() {

        if (estaVazia())
            return null;

        return dados[inicio];
    }

    // Verifica se está vazia
    public boolean estaVazia() {
        return tamanho == 0;
    }

    // Verifica se está cheia
    public boolean estaCheia() {
        return tamanho == dados.length;
    }

    // Retorna quantidade de elementos
    public int tamanho() {
        return tamanho;
    }

    // Imprime elementos da fila
    public void imprimir() {

        for (int i = 0; i < tamanho; i++) {

            // Percorre respeitando circularidade
            int indice = (inicio + i) % dados.length;

            System.out.print(dados[indice] + " ");
        }

        System.out.println();
    }

    // Método principal para teste
    public static void main(String[] args) {

        Nove_FilaEstatica fila = new Nove_FilaEstatica(5);

        fila.enfileirar(10);
        fila.enfileirar(20);
        fila.enfileirar(30);

        System.out.print("Fila: ");
        fila.imprimir();

        System.out.println("Removido: " + fila.desenfileirar());

        System.out.print("Após remoção: ");
        fila.imprimir();

        System.out.println("Frente: " + fila.frente());
        System.out.println("Tamanho: " + fila.tamanho());
    }
}
