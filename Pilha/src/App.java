public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("=== SIMULAÇÃO DA PILHA DE PRATOS DA CANTINA ===\n");
        
        PilhaDePratos pilha = new PilhaDePratos(10);
        
        System.out.println("Estado inicial da pilha:");
        pilha.exibirEstado();
        
        System.out.println("1. ADICIONANDO 5 PRATOS À PILHA:");
        System.out.println("================================");
        pilha.push("Prato Azul");
        pilha.push("Prato Verde");
        pilha.push("Prato Amarelo");
        pilha.push("Prato Vermelho");
        pilha.push("Prato Branco");
        
        System.out.println("\nEstado após adicionar 5 pratos:");
        pilha.exibirEstado();
        
        System.out.println("2. RETIRANDO 2 PRATOS:");
        System.out.println("======================");
        String primeiroPrato = pilha.pop();
        String segundoPrato = pilha.pop();
        
        System.out.println("\nPratos retirados:");
        System.out.println("- Primeiro prato retirado: " + primeiroPrato);
        System.out.println("- Segundo prato retirado: " + segundoPrato);
        
        System.out.println("\n3. CONSULTANDO O PRATO DO TOPO:");
        System.out.println("===============================");
        String pratoNoTopo = pilha.peek();
        System.out.println("Prato no topo da pilha: " + pratoNoTopo);
        
        System.out.println("\n4. ESTADO FINAL DA PILHA:");
        System.out.println("=========================");
        pilha.exibirEstado();
        
        System.out.println("5. DEMONSTRAÇÕES ADICIONAIS:");
        System.out.println("============================");
        
        System.out.println("Tentando adicionar mais pratos...");
        pilha.push("Prato Roxo");
        pilha.push("Prato Laranja");
        pilha.push("Prato Rosa");
        pilha.push("Prato Cinza");
        pilha.push("Prato Marrom");
        pilha.push("Prato Dourado");
        
        System.out.println("\nEstado após tentar adicionar mais pratos:");
        pilha.exibirEstado();
        
        System.out.println("Retirando todos os pratos restantes...");
        while (!pilha.isEmpty()) {
            pilha.pop();
        }
        
        System.out.println("\nEstado após retirar todos os pratos:");
        pilha.exibirEstado();
        
        System.out.println("Tentando operações em pilha vazia:");
        pilha.pop();
        pilha.peek();
        
        System.out.println("\n=== DESAFIO EXTRA: SIMULAÇÃO DE ERROS ===");
        System.out.println("==========================================");
        
        System.out.println("\n1. TESTANDO ERRO: Retirar prato de pilha vazia");
        System.out.println("==============================================");
        PilhaDePratos pilhaVazia = new PilhaDePratos(5);
        System.out.println("Tentando retirar prato de uma pilha vazia:");
        pilhaVazia.pop();
        
        System.out.println("\n2. TESTANDO ERRO: Adicionar prato em pilha cheia");
        System.out.println("================================================");
        PilhaDePratos pilhaCheia = new PilhaDePratos(3);
        System.out.println("Enchendo a pilha com 3 pratos:");
        pilhaCheia.push("Prato 1");
        pilhaCheia.push("Prato 2");
        pilhaCheia.push("Prato 3");
        
        System.out.println("\nEstado da pilha cheia:");
        pilhaCheia.exibirEstado();
        
        System.out.println("Tentando adicionar mais um prato (deve dar erro):");
        pilhaCheia.push("Prato Extra");
        
        System.out.println("\n3. TESTANDO ERRO: Consultar prato em pilha vazia");
        System.out.println("================================================");
        System.out.println("Tentando consultar prato em pilha vazia:");
        pilhaVazia.peek();
        
        System.out.println("\n4. DEMONSTRAÇÃO: Recuperação de erros");
        System.out.println("=====================================");
        System.out.println("Adicionando pratos após erro:");
        pilhaVazia.push("Prato Recuperado 1");
        pilhaVazia.push("Prato Recuperado 2");
        
        System.out.println("\nEstado da pilha após recuperação:");
        pilhaVazia.exibirEstado();
        
        System.out.println("\nRetirando pratos após recuperação:");
        pilhaVazia.pop();
        pilhaVazia.pop();
        
        System.out.println("\n=== SIMULAÇÃO CONCLUÍDA ===");
    }
}
