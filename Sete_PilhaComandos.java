package FILA_LISTA_PILHA;

import java.util.Arrays;

class Pilha {

    private int[] elementos;
    private int topo;

    public Pilha(int capacidade) {
        elementos = new int[capacidade];
        topo = -1;
    }

    // Verifica se está vazia
    public boolean isEmpty() {
        return topo == -1;
    }

    // Empilha elemento
    public void push(int valor) {
        if (topo == elementos.length - 1) {
            throw new RuntimeException("Pilha cheia");
        }
        elementos[++topo] = valor;
    }

    // Remove elemento do topo
    public int pop() {
        if (isEmpty()) {
            throw new RuntimeException("Pilha vazia");
        }
        return elementos[topo--];
    }

    // Consulta topo
    public int peek() {
        if (isEmpty()) {
            throw new RuntimeException("Pilha vazia");
        }
        return elementos[topo];
    }

    // Tamanho da pilha
    public int size() {
        return topo + 1;
    }

    // Exibir conteúdo atual
    public String mostrar() {
        if (isEmpty()) {
            return "[]";
        }
        return Arrays.toString(Arrays.copyOfRange(elementos, 0, topo + 1));
    }
}

public class Sete_PilhaComandos {

    public static void main(String[] args) {

        Pilha S = new Pilha(10);

        System.out.println("is_empty(S) → " + S.isEmpty());
        System.out.println("Conteúdo: " + S.mostrar());
        System.out.println();

        S.push(4);
        System.out.println("push(4)");
        System.out.println("Conteúdo: " + S.mostrar());
        System.out.println();

        S.push(9);
        System.out.println("push(9)");
        System.out.println("Conteúdo: " + S.mostrar());
        System.out.println();

        System.out.println("peek(S) → " + S.peek());
        System.out.println("Conteúdo: " + S.mostrar());
        System.out.println();

        S.push(5);
        System.out.println("push(5)");
        System.out.println("Conteúdo: " + S.mostrar());
        System.out.println();

        System.out.println("size(S) → " + S.size());
        System.out.println();

        System.out.println("is_empty(S) → " + S.isEmpty());
        System.out.println();

        S.push(8);
        System.out.println("push(8)");
        System.out.println("Conteúdo: " + S.mostrar());
        System.out.println();

        System.out.println("pop(S) → " + S.pop());
        System.out.println("Conteúdo: " + S.mostrar());
        System.out.println();

        System.out.println("pop(S) → " + S.pop());
        System.out.println("Conteúdo: " + S.mostrar());
        System.out.println();

        System.out.println("size(S) → " + S.size());
        System.out.println("Conteúdo final: " + S.mostrar());
    }

    public static class PilhaMinha {




    }
}
