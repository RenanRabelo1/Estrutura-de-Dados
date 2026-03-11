package FILA_LISTA_PILHA;

public class MinhaPilha {

    private int [] elementos;
    private int topo;

    public MinhaPilha(int capacidade){
        elementos = new int[capacidade];
        topo = -1;
    }

    public boolean isEmpty(){
        return topo == -1;
    }

    public void push(int valor){
        if(topo == elementos.length - 1){
           throw new RuntimeException("Pilha Cheia");
        }
        elementos[++topo] = valor;
    }


    public int pop(){
        if(isEmpty()){
            throw new RuntimeException("A pilha está vazia");
        }
       return elementos[topo--];
    }

    public int peek(){
        if(isEmpty()){
            throw new RuntimeException("A pilha está vazia");
        }
        return elementos[topo];
    }

    public int size(){return topo+1;}

    public boolean verificarParenteses(String expressão){

        MinhaPilha pilha = new MinhaPilha(expressão.length());

        for(int i = 0; i < expressão.length(); i++){

            char caractere = expressão.charAt(i);
            if(caractere == '('){
                pilha.push(1);
            } else if (caractere == ')') {
                if(pilha.isEmpty()){
                    return false;
                }
                pilha.pop();
            }
        }
        return pilha.isEmpty();
    }

    public static void main(String[] args) {

        MinhaPilha pilhateste = new MinhaPilha(15);

        boolean resultado = pilhateste.verificarParenteses("(4+5)+(6x4)x(2+5)");
        System.out.println("A expressão está: " + resultado);

    }
}

