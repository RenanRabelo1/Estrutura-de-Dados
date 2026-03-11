package FILA_LISTA_PILHA;

public class MinhaLista {


    private int[] dados;
    private int tamanho;


    public MinhaLista(int capacidade) {

        dados = new int[capacidade];

        tamanho = 0;
    }


    public boolean Inserir(int valor) {

        if (IsFull()) {
            System.out.println("A lista está cheia");
            return false;
        }

        dados[tamanho] = valor;
        tamanho++;
        return true;
    }


    public boolean InserirOrdenado(int valor) {

        if (tamanho >= dados.length) {
            System.out.println("A lista está cheia");
        }

        int i = 0;

        while (i < tamanho && dados[i] < valor) {
            i++;
        }
            for (int j = tamanho; j > i; j--){
                dados[j] = dados[j - 1];
        }

        dados[i] = valor;
        tamanho++;
        return true;
        }



    public boolean Remover(int valor){

        if(Buscar(valor)){

            for(int i = 0; i < tamanho; i++){
                if(dados[i] == valor){

                    for(int j = i; j < tamanho - 1; j++){
                        dados[j] = dados[j+1];

                    }
                    tamanho--;
                    dados[tamanho] = 0;
                    return true;
                }
            }
        }

      return false;

    }

    public boolean Buscar(int valor){

        for(int i = 0; i < tamanho; i++){
            if(valor == dados[i]){
                System.out.println("O " + valor + " Está na lista");
                return true;
            }
        }
        return false;
    }


    public boolean IsFull(){
        return tamanho == dados.length;
    }
    public boolean IsEmpty(){
        return tamanho == 0;
    }

    public int Tamanho(){
        return tamanho;
    }


    public void Imprimir(){

        for(int i = 0; i < tamanho; i++){
            System.out.println(dados[i] + " ");
        }
        System.out.println();
    }


    public static void main(String[] args) {


        MinhaLista Ml = new MinhaLista(5);

        Ml.Inserir(40);
        Ml.Inserir(30);
        Ml.Inserir(20);

        Ml.Imprimir();

        Ml.Remover(20);

        Ml.Imprimir();

        Ml.Buscar(10);

        Ml.Buscar(40);

        MinhaLista LO = new MinhaLista(10);

        System.out.println("Lista aí:");
        LO.InserirOrdenado(50);
        LO.InserirOrdenado(30);
        LO.InserirOrdenado(40);
        LO.InserirOrdenado(20);
        LO.InserirOrdenado(100);
        LO.InserirOrdenado(25);

        LO.Imprimir();

    }
}
