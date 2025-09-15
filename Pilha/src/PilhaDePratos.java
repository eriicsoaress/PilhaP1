public class PilhaDePratos {
    private String[] pratos;
    private int topo;
    private int capacidade;
    
    public PilhaDePratos(int capacidade) {
        this.capacidade = capacidade;
        this.pratos = new String[capacidade];
        this.topo = -1;
    }
    
    public boolean push(String prato) {
        if (isFull()) {
            System.out.println("Erro: A pilha está cheia! Não é possível adicionar mais pratos.");
            return false;
        }
        topo++;
        pratos[topo] = prato;
        System.out.println("Prato '" + prato + "' adicionado à pilha.");
        return true;
    }
    
    public String pop() {
        if (isEmpty()) {
            System.out.println("Erro: A pilha está vazia! Não há pratos para retirar.");
            return null;
        }
        String pratoRemovido = pratos[topo];
        pratos[topo] = null;
        topo--;
        System.out.println("Prato '" + pratoRemovido + "' foi retirado da pilha.");
        return pratoRemovido;
    }
    
    public String peek() {
        if (isEmpty()) {
            System.out.println("A pilha está vazia! Não há pratos disponíveis.");
            return null;
        }
        return pratos[topo];
    }
    
    public boolean isEmpty() {
        return topo == -1;
    }
    
    public boolean isFull() {
        return topo == capacidade - 1;
    }
    
    public void exibirEstado() {
        System.out.println("\n=== Estado da Pilha de Pratos ===");
        if (isEmpty()) {
            System.out.println("A pilha está vazia.");
        } else {
            System.out.println("Pratos na pilha (do topo para a base):");
            for (int i = topo; i >= 0; i--) {
                System.out.println("  " + (topo - i + 1) + "º: " + pratos[i]);
            }
            System.out.println("Próximo prato disponível: " + peek());
        }
        System.out.println("Capacidade: " + capacidade + " | Pratos atuais: " + (topo + 1));
        System.out.println("===============================\n");
    }
    
    public int tamanho() {
        return topo + 1;
    }
}
