public class Pilha {

    private int[] array;
    private int topo; 
    private int capacidade;

    public Pilha(int capacidadeMaxima) {
        this.capacidade = capacidadeMaxima;
        this.array = new int[capacidadeMaxima];
        this.topo = -1;
        System.out.println("Pilha criada com capacidade máxima de " + capacidadeMaxima + ".");
    }

    public boolean isEmpty() {
        return topo == -1;
    }

    public boolean isFull() {
        return topo == capacidade - 1;
    }

    public void push(int valor) {
        if (isFull()) {
            System.out.println("ERRO: Pilha cheia. Não é possível inserir o valor " + valor);
            return;
        }
        topo++; 
        array[topo] = valor;
        System.out.println("PUSH: Valor " + valor + " inserido no topo.");
    }

    public int pop() {
        if (isEmpty()) {
            System.out.println("ERRO: Pilha vazia. Não é possível remover.");
            return -1;
        }
        int valorRemovido = array[topo];
        topo--; 
        return valorRemovido;
    }

    public int peek() {
        if (isEmpty()) {
            System.out.println("ERRO: Pilha vazia.");
            return -1;
        }
        return array[topo];
    }
    
    public static void main(String[] args) {
        
        Pilha minhaPilha = new Pilha(5);
        
        System.out.println("\n--- 1. Inserção de Elementos (PUSH) ---");
        
        minhaPilha.push(10); 
        minhaPilha.push(20);
        minhaPilha.push(30);

        System.out.println("\n--- 2. Consulta do Topo (PEEK) ---");
        
        int topo = minhaPilha.peek();
        if (topo != -1) {
            System.out.println("Elemento atual no topo (PEEK): " + topo);
        }

        System.out.println("\n--- 3. Remoção de Todos os Elementos (POP) ---");
        
        while (!minhaPilha.isEmpty()) {
            int valorRemovido = minhaPilha.pop();
            System.out.println("POP: Valor " + valorRemovido + " removido do topo.");
        }

        System.out.println("\n--- 4. Status Final ---");
        System.out.println("A pilha está vazia? " + minhaPilha.isEmpty());
        
        minhaPilha.pop(); 
    }
}