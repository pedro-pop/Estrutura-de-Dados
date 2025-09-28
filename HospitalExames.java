import java.util.Scanner;
import java.util.Stack;

public class HospitalExames {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Stack<String> pilhaExames = new Stack<>();
        
        System.out.println("Digite os exames realizados (digite 'fim' para encerrar):");
        while (true) {
            String exame = scanner.nextLine();
            if (exame.equalsIgnoreCase("fim")) {
                break;
            }
            pilhaExames.push(exame); // adiciona exame na pilha
        }
        
        System.out.println("\nExames na ordem inversa:");
        while (!pilhaExames.isEmpty()) {
            System.out.println(pilhaExames.pop()); // remove e imprime do último para o primeiro
        }

        scanner.close();
    }
}