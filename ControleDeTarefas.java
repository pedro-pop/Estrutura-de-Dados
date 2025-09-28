import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class ControleDeTarefas {

    public static void main(String[] args) {
        
        // 1. Definição das Estruturas de Dados
        // ---------------------------------------------------------------------
        // Fila (Queue): Usada para tarefas normais (FIFO). 
        // Usamos LinkedList pois implementa a interface Queue.
        Queue<String> filaNormal = new LinkedList<>(); 
        
        // Pilha (Stack): Usada para tarefas prioritárias (LIFO).
        Stack<String> pilhaPrioritaria = new Stack<>();
        
        System.out.println("--- 1. Inserção de Tarefas no Sistema ---");

        // 2. Simulação da Chegada e Inserção de Tarefas
        // ---------------------------------------------------------------------

        // Tarefa 1 (Normal) - Inserida na Fila (FIFO)
        filaNormal.offer("T1: Fazer Relatório Mensal"); 
        System.out.println("Chegou T1 (Normal) -> Inserida na Fila.");

        // Tarefa 2 (Prioritária) - Inserida na Pilha (LIFO)
        pilhaPrioritaria.push("T2: Correção de Bug Crítico"); 
        System.out.println("Chegou T2 (Prioritária) -> Movida para a Pilha.");

        // Tarefa 3 (Normal) - Inserida na Fila (FIFO)
        filaNormal.offer("T3: Atualizar Documentação");
        System.out.println("Chegou T3 (Normal) -> Inserida na Fila.");
        
        // Tarefa 4 (Prioritária) - Inserida na Pilha (LIFO)
        // Esta será a última a entrar na pilha, mas a PRIMEIRA a sair (LIFO).
        pilhaPrioritaria.push("T4: Reunião de Emergência"); 
        System.out.println("Chegou T4 (Prioritária) -> Movida para a Pilha.");

        System.out.println("\n--- 2. Início da Execução de Tarefas ---");

        // 3. Execução das Tarefas - A Pilha Tem Prioridade
        // ---------------------------------------------------------------------
        
        // Loop para esvaziar a Pilha (Execução LIFO)
        System.out.println("\n*** Executando Tarefas Prioritárias (Pilha - LIFO) ***");
        
        // A execução ocorre enquanto a pilha não estiver vazia.
        while (!pilhaPrioritaria.isEmpty()) {
            // .pop() remove o elemento do topo (o último inserido) e o retorna.
            String tarefa = pilhaPrioritaria.pop();
            System.out.println("EXECUTADA: " + tarefa);
        }
        
        /*
         * JUSTIFICATIVA:
         * A T4 (Reunião) foi a última a entrar na Pilha, 
         * por isso é a primeira a ser executada (LIFO).
         * Em seguida, a T2 (Bug Crítico) é executada.
         */
        
        // 4. Execução das Tarefas Normais
        // ---------------------------------------------------------------------
        
        // Loop para esvaziar a Fila (Execução FIFO)
        System.out.println("\n*** Executando Tarefas Normais (Fila - FIFO) ***");
        
        // A execução ocorre somente após a pilha estar vazia.
        while (!filaNormal.isEmpty()) {
            // .poll() remove o elemento da frente (o primeiro inserido) e o retorna.
            String tarefa = filaNormal.poll();
            System.out.println("EXECUTADA: " + tarefa);
        }

        /*
         * JUSTIFICATIVA:
         * A T1 (Relatório) foi a primeira a entrar na Fila, 
         * por isso é a primeira a ser executada (FIFO).
         * Em seguida, a T3 (Documentação) é executada.
         */
        
        System.out.println("\n--- 3. Conclusão: Todas as tarefas foram executadas. ---");
    }
}