import java.util.LinkedList;
import java.util.Scanner;

public class VerificaExpressao {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite uma expressão para verificar:");
        String expressao = sc.nextLine();

        if (verificarExpressao(expressao)) {
            System.out.println("Expressão CORRETA!");
        } else {
            System.out.println("Expressão INCORRETA!");
        }

        sc.close();
    }

    public static boolean verificarExpressao(String exp) {
        LinkedList<Character> pilha = new LinkedList<>();

        for (int i = 0; i < exp.length(); i++) {
            char c = exp.charAt(i);

            
            if (c == '(' || c == '[' || c == '{') {
                pilha.push(c);
            } 
           
            else if (c == ')' || c == ']' || c == '}') {
                if (pilha.isEmpty()) {
                    return false; 
                }
                char topo = pilha.pop();
                if (!correspondem(topo, c)) {
                    return false; 
                }
            }
        }

        
        return pilha.isEmpty();
    }

    public static boolean correspondem(char abre, char fecha) {
        return (abre == '(' && fecha == ')') ||
               (abre == '[' && fecha == ']') ||
               (abre == '{' && fecha == '}');
    }
}
