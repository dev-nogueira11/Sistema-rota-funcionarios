package org.example;

public class TesteSistema {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE ROTAS - TESTE COMPLETO ===\n");

        // 1. CRIAR MOTORISTA
        Motorista motorista1 = new Motorista("Carlos Rota", "55555",
                "carlos@empresa.com",
                "12345678900", "Mercedes 2022", "Linha Leste");

        // 2. CRIAR FUNCIONÁRIOS
        Funcionario func1 = new Funcionario("João Silva", "12345",
                "joao@email",
                "Ponto da Praça", "07:30");

        Funcionario func2 = new Funcionario("Maria Souza", "67890",
                "maria@email.com",
                "Ponto do Centro", "08:15");

        Funcionario func3 = new Funcionario("José Santos", "11223",
                "jose@email.com",
                "Ponto do Shopping", "07:45");

        // Testes com validação (Melhoria 1)
        System.out.println("\n=== TESTANDO VALIDAÇÕES ===");

        // Teste 1 - nome vazio
        try {
            Rota rotaInvalida = new Rota("", "07:00", motorista1);
        } catch (IllegalArgumentException e) {
            System.out.println("✅ Teste 1 funcionou: " + e.getMessage());
        }

        // Teste 2 - horário vazio
        try {
            Rota rotaInvalida2 = new Rota("Linha Teste", "", motorista1);
        } catch (IllegalArgumentException e) {
            System.out.println("✅ Teste 2 funcionou: " + e.getMessage());
        }

        // Teste 3 - motorista nulo
        try {
            Rota rotaInvalida3 = new Rota("Linha Teste", "07:00", null);
        } catch (IllegalArgumentException e) {
            System.out.println("✅ Teste 3 funcionou: " + e.getMessage());
        }

        // 3. CRIAR ROTA VÁLIDA
        System.out.println("\n=== CRIANDO ROTA VÁLIDA ===");
        Rota rotaLeste = new Rota("Linha Leste", "07:00", motorista1);

        // 4. ADICIONAR PARADAS
        System.out.println("\n=== ADICIONANDO PARADAS ===");
        rotaLeste.adicionarParada("Terminal Central");
        rotaLeste.adicionarParada("Shopping");
        rotaLeste.adicionarParada("Praça da Matriz");
        rotaLeste.adicionarParada("Empresa");

        // 5. ADICIONAR FUNCIONÁRIOS À ROTA
        System.out.println("\n=== ADICIONANDO FUNCIONÁRIOS ===");
        rotaLeste.adicionarFuncionario(func1);
        rotaLeste.adicionarFuncionario(func2);
        rotaLeste.adicionarFuncionario(func3);

        // 6. EXIBIR ROTA COMPLETA
        System.out.println("\n=== EXIBINDO ROTA COMPLETA ===");
        rotaLeste.exibirRota();
    }
}
