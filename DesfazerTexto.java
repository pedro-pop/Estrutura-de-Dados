import java.util.Scanner;
import java.util.Stack;

public class DesfazerTexto {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Stack<String> acoes = new Stack<>(); // pilha para armazenar ações

        String comando;
        do {
            System.out.println("\nDigite uma ação (ou 'desfazer' para desfazer a última ação, 'sair' para encerrar):");
            comando = scanner.nextLine();

            if (comando.equalsIgnoreCase("desfazer")) {
                if (!acoes.isEmpty()) {
                    String ultimaAcao = acoes.pop(); // remove a última ação
                    System.out.println("Ação desfeita: " + ultimaAcao);
                } else {
                    System.out.println("Nenhuma ação para desfazer.");
                }
            } else if (!comando.equalsIgnoreCase("sair")) {
                acoes.push(comando); // adiciona nova ação à pilha
                System.out.println("Ação realizada: " + comando);
            }

        } while (!comando.equalsIgnoreCase("sair"));

        System.out.println("Programa encerrado!");
        scanner.close();
    }
}