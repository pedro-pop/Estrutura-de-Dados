public class Fila {

    private int[] array;
    private int inicio; 
    private int fim;
    private int tamanhoAtual;
    private int capacidade;

    public Fila(int capacidadeMaxima) {
        this.capacidade = capacidadeMaxima;
        this.array = new int[capacidadeMaxima];
        this.inicio = 0;
        this.fim = -1;
        this.tamanhoAtual = 0;
        System.out.println("Fila criada com capacidade máxima de " + capacidadeMaxima + ".");
    }

    public boolean isEmpty() {
        return tamanhoAtual == 0;
    }

    public boolean isFull() {
        return tamanhoAtual == capacidade;
    }

    public void enqueue(int valor) {
        if (isFull()) {
            System.out.println("ERRO: Fila cheia. Não é possível inserir o valor " + valor);
            return;
        }
        
        fim = (fim + 1) % capacidade; 
        array[fim] = valor;
        tamanhoAtual++;
        System.out.println("ENQUEUE: Valor " + valor + " inserido no final da Fila.");
    }

    public int dequeue() {
        if (isEmpty()) {
            System.out.println("ERRO: Fila vazia. Não é possível remover.");
            return -1;
        }
        
        int valorRemovido = array[inicio];
        inicio = (inicio + 1) % capacidade; 
        tamanhoAtual--;
        return valorRemovido;
    }

    public int peek() {
        if (isEmpty()) {
            System.out.println("ERRO: Fila vazia.");
            return -1;
        }
        return array[inicio];
    }
    
    // -------------------------------------------------------------------------
    // Método Main para Demonstração
    // -------------------------------------------------------------------------

    public static void main(String[] args) {
        
        Fila minhaFila = new Fila(5);
        
        System.out.println("\n--- 1. Inserção de Elementos (ENQUEUE) ---");
        
        // Insira três valores
        minhaFila.enqueue(100); 
        minhaFila.enqueue(200);
        minhaFila.enqueue(300);

        System.out.println("\n--- 2. Consulta do Primeiro Elemento (PEEK) ---");
        
        // Exiba o primeiro elemento (sem remover)
        int primeiro = minhaFila.peek();
        if (primeiro != -1) {
            System.out.println("Primeiro elemento (PEEK): " + primeiro);
        }

        System.out.println("\n--- 3. Remoção de Todos os Elementos (DEQUEUE) ---");
        
        // Remove todos os elementos mostrando a saída no console
        // O loop continua enquanto a fila não estiver vazia
        while (!minhaFila.isEmpty()) {
            int valorRemovido = minhaFila.dequeue();
            System.out.println("DEQUEUE: Valor " + valorRemovido + " removido do início.");
        }

        System.out.println("\n--- 4. Status Final ---");
        System.out.println("A fila está vazia? " + minhaFila.isEmpty());
        
        // Demonstração de DEQUEUE em fila vazia
        minhaFila.dequeue(); 
    }
}