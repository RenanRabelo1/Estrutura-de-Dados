package FILA_LISTA_PILHA;

public class MinhaFila {

    private int [] dados;
    private int inicio;
    private int fim;
    private int tamanho;


    public MinhaFila(int capacidade){

        dados = new int[capacidade];

        inicio = 0;
        fim = 0;
        tamanho = 0;
    }

    public boolean isEmpty(){
       return tamanho == 0;
    }

    public boolean EnQue(int valor){

        if (tamanho == dados.length){
            System.out.println("Fila Cheia");
            return false;
        }

       dados[fim] = valor;

        fim = (fim + 1) % dados.length;
        tamanho++;
        return true;
    }

    public int DeQue(){

        if (isEmpty()){
            System.out.println("Fila Vazia");
            return -1;
        }

        int valor = dados[inicio];

        inicio = (inicio + 1) % dados.length;
        tamanho--;
        return valor;
    }

    public int peek(){
        return dados[inicio];
    }

public void ListaInteira(){

        for(int i = 0; i < tamanho; i++){

            int indice = (inicio + i) % dados.length;

            System.out.println(i+1 + "°:" + dados[indice]);
        }
    System.out.println();
}
public int Tamanho(){return tamanho;}

    public int Ultimo(){
        int indiceultimo = (inicio + tamanho - 1) % dados.length;
        return dados[indiceultimo];
            }
            public int UltimoF(){
        return dados[fim];
            }

    public static void main(String[] args) {
        MinhaFila fila = new MinhaFila(5);



        fila.EnQue(15);
        fila.EnQue(50);
        fila.EnQue(40);

        System.out.println("Primeiro da fila: ");
        System.out.println(fila.peek());
        System.out.println();
        System.out.println("último da fila: ");
        System.out.println(fila.Ultimo());
        System.out.println("Teste último:");
        System.out.println(fila.UltimoF());

        System.out.println("Como tá a lista: ");

        fila.ListaInteira();

        System.out.println("Tamanho da fila:");
        System.out.println(fila.Tamanho());

        System.out.println("Tirei o primeiro da fila:");

        fila.DeQue();

        System.out.println("Nova fila:");
        fila.ListaInteira();
        System.out.println("Novo primeiro da fila:");
        System.out.println(fila.peek());
        System.out.println("Novo último da fila: ");
        System.out.println(fila.Ultimo());
        System.out.println("Teste último:");
        System.out.println(fila.UltimoF());
        System.out.println("Novo tamanho da fila: ");
        System.out.println(fila.Tamanho());

        fila.EnQue(30);

        System.out.println("Nova fila:");
        fila.ListaInteira();
        System.out.println("Novo último da fila:");
        System.out.println(fila.Ultimo());
        System.out.println("Teste último:");
        System.out.println(fila.UltimoF());
        System.out.println("Novo tamanho da fila:");
        System.out.println(fila.Tamanho());

    }

}
