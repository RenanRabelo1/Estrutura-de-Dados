package FILA_LISTA_PILHA;

import java.util.Stack;


//Você deve desenvolver um algoritmo que verifique se uma expressão possui delimitadores balanceados.

//A expressão pode conter:
//() → parênteses, {} → chaves, [] → colchetes

//Regras:
//Uma expressão é considerada correta quando:
//Todo símbolo de abertura tem um correspondente de fechamento.
//A ordem está correta.
//Não há fechamento sem abertura correspondente.

//Exemplos válidos:
//(a + b)
//{[2 + 3] * (5 - 1)}
//((A+B) * C)

//Exemplos inválidos:
//(a + b]
//{(2 + 3)
//([)]

public class Oito_EX_PILHA_VerificadorBalanceamento {

    public static boolean verificarExpressao(String expressao) {

        Stack<Character> pilha = new Stack<>();

        for (int i = 0; i < expressao.length(); i++) {
            char c = expressao.charAt(i);

            // Se for símbolo de abertura, empilha
            if (c == '(' || c == '{' || c == '[') {
                pilha.push(c);
            }

            // Se for símbolo de fechamento
            if (c == ')' || c == '}' || c == ']') {

                if (pilha.isEmpty()) {
                    return false;
                }

                char topo = pilha.pop();

                if (!ehParCorrespondente(topo, c)) {
                    return false;
                }
            }
        }

        // Se pilha estiver vazia, está balanceado
        return pilha.isEmpty();
    }

    private static boolean ehParCorrespondente(char abertura, char fechamento) {
        if (abertura == '(' && fechamento == ')') return true;
        if (abertura == '{' && fechamento == '}') return true;
        if (abertura == '[' && fechamento == ']') return true;
        return false;
    }

    public static void main(String[] args) {

        String expressao1 = "{[2 + 3] * (5 - 1)}";
        String expressao2 = "([)]";

        System.out.println("Expressão: " + expressao1);
        System.out.println("Balanceada? " + verificarExpressao(expressao1));
        System.out.println();

        System.out.println("Expressão: " + expressao2);
        System.out.println("Balanceada? " + verificarExpressao(expressao2));
    }
}
