package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MenuSistema {

    private static Scanner scanner = new Scanner(System.in);
    private static List<Motorista> motoristas = new ArrayList<>();
    private static List<Funcionario> funcionarios = new ArrayList<>();
    private static List<Rota> rotas = new ArrayList<>();

    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE ROTAS DE FUNCIONÁRIOS ===\n");

        // CARREGAR DADOS SALVOS
        carregarDados();

        int opcao;
        do {
            exibirMenu();
            opcao = lerInteiro("Escolha: ");

            switch (opcao) {
                case 1:
                    cadastrarMotorista();
                    break;
                case 2:
                    cadastrarFuncionario();
                    break;
                case 3:
                    cadastrarRota();
                    break;
                case 4:
                    adicionarParadaRota();
                    break;
                case 5:
                    adicionarFuncionarioRota();
                    break;
                case 6:
                    listarMotoristas();
                    break;
                case 7:
                    listarFuncionarios();
                    break;
                case 8:
                    listarRotas();
                    break;
                case 9:
                    exibirRotaDetalhada();
                    break;
                case 10:
                    salvarDados();
                    break;
                case 11:
                    buscarFuncionariosPorRota();
                    break;
                case 12:
                    buscarFuncionarioPorMatricula();
                    break;
                case 0:
                    salvarDados(); // Salvar antes de sair
                    System.out.println("\nEncerrando sistema... Até mais!");
                    break;
                default:
                    System.out.println("❌ Opção inválida! Tente novamente.");
            }
        } while (opcao != 0);

        scanner.close();
    }

    private static void exibirMenu() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║            MENU PRINCIPAL              ║");
        System.out.println("╠════════════════════════════════════════╣");
        System.out.println("║ 1 - Cadastrar Motorista                ║");
        System.out.println("║ 2 - Cadastrar Funcionário              ║");
        System.out.println("║ 3 - Cadastrar Rota                     ║");
        System.out.println("║ 4 - Adicionar Parada à Rota            ║");
        System.out.println("║ 5 - Adicionar Funcionário à Rota       ║");
        System.out.println("║ 6 - Listar Motoristas                  ║");
        System.out.println("║ 7 - Listar Funcionários                ║");
        System.out.println("║ 8 - Listar Rotas                       ║");
        System.out.println("║ 9 - Exibir Rota Detalhada              ║");
        System.out.println("║10 - Salvar dados manualmente           ║");
        System.out.println("║11 - Buscar funcionários por rota       ║");
        System.out.println("║12 - Buscar funcionário por matrícula   ║");
        System.out.println("║ 0 - Sair (salva automaticamente)       ║");
        System.out.println("╚════════════════════════════════════════╝");
    }

    private static void carregarDados() {
        System.out.println("📂 Carregando dados salvos...");
        motoristas = GerenciadorArquivos.carregarMotoristas();
        funcionarios = GerenciadorArquivos.carregarFuncionarios();
        rotas = GerenciadorArquivos.carregarRotas();

        // Se não há dados, carregar exemplos
        if (motoristas.isEmpty() && funcionarios.isEmpty() && rotas.isEmpty()) {
            System.out.println("📌 Nenhum dado encontrado. Carregando dados de exemplo...");
            carregarDadosExemplo();
        }
    }

    private static void salvarDados() {
        System.out.println("\n💾 Salvando dados...");
        GerenciadorArquivos.salvarMotoristas(motoristas);
        GerenciadorArquivos.salvarFuncionarios(funcionarios);
        GerenciadorArquivos.salvarRotas(rotas);
    }

    private static void cadastrarMotorista() {
        System.out.println("\n--- CADASTRO DE MOTORISTA ---");

        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        System.out.print("Matrícula: ");
        String matricula = scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.print("CNH: ");
        String cnh = scanner.nextLine();

        System.out.print("Veículo: ");
        String veiculo = scanner.nextLine();

        System.out.print("Rota (nome): ");
        String rotaNome = scanner.nextLine();

        Motorista motorista = new Motorista(nome, matricula, email, cnh, veiculo, rotaNome);
        motoristas.add(motorista);

        System.out.println("✅ Motorista cadastrado com sucesso!");
        salvarDados(); // Salva automaticamente após cadastrar
    }

    private static void cadastrarFuncionario() {
        System.out.println("\n--- CADASTRO DE FUNCIONÁRIO ---");

        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        System.out.print("Matrícula: ");
        String matricula = scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.print("Ponto de embarque: ");
        String pontoEmbarque = scanner.nextLine();

        System.out.print("Horário: ");
        String horario = scanner.nextLine();

        Funcionario funcionario = new Funcionario(nome, matricula, email, pontoEmbarque, horario);
        funcionarios.add(funcionario);

        System.out.println("✅ Funcionário cadastrado com sucesso!");
        salvarDados(); // Salva automaticamente após cadastrar
    }

    private static void cadastrarRota() {
        System.out.println("\n--- CADASTRO DE ROTA ---");

        System.out.print("Nome da rota: ");
        String nome = scanner.nextLine();

        System.out.print("Horário de saída (HH:MM): ");
        String horario = scanner.nextLine();

        if (motoristas.isEmpty()) {
            System.out.println("❌ Nenhum motorista cadastrado. Cadastre um motorista primeiro!");
            return;
        }

        System.out.println("\nMotoristas disponíveis:");
        for (int i = 0; i < motoristas.size(); i++) {
            System.out.println((i+1) + " - " + motoristas.get(i).getNome());
        }

        int opcao = lerInteiro("Escolha o motorista: ");

        if (opcao < 1 || opcao > motoristas.size()) {
            System.out.println("❌ Opção inválida!");
            return;
        }

        Motorista motorista = motoristas.get(opcao - 1);

        try {
            Rota rota = new Rota(nome, horario, motorista);
            rotas.add(rota);
            System.out.println("✅ Rota cadastrada com sucesso!");
            salvarDados(); // Salva automaticamente após cadastrar
        } catch (IllegalArgumentException e) {
            System.out.println("❌ Erro: " + e.getMessage());
        }
    }

    private static void adicionarParadaRota() {
        if (rotas.isEmpty()) {
            System.out.println("❌ Nenhuma rota cadastrada.");
            return;
        }

        System.out.println("\n--- ADICIONAR PARADA À ROTA ---");

        System.out.println("Rotas disponíveis:");
        for (int i = 0; i < rotas.size(); i++) {
            System.out.println((i+1) + " - " + rotas.get(i).getNome());
        }

        int opcao = lerInteiro("Escolha a rota: ");

        if (opcao < 1 || opcao > rotas.size()) {
            System.out.println("❌ Opção inválida!");
            return;
        }

        System.out.print("Nome da parada: ");
        String parada = scanner.nextLine();

        rotas.get(opcao - 1).adicionarParada(parada);
        salvarDados(); // Salva automaticamente após adicionar
    }

    private static void adicionarFuncionarioRota() {
        if (rotas.isEmpty()) {
            System.out.println("❌ Nenhuma rota cadastrada.");
            return;
        }

        if (funcionarios.isEmpty()) {
            System.out.println("❌ Nenhum funcionário cadastrado.");
            return;
        }

        System.out.println("\n--- ADICIONAR FUNCIONÁRIO À ROTA ---");

        System.out.println("Rotas disponíveis:");
        for (int i = 0; i < rotas.size(); i++) {
            System.out.println((i+1) + " - " + rotas.get(i).getNome());
        }

        int opcaoRota = lerInteiro("Escolha a rota: ");

        if (opcaoRota < 1 || opcaoRota > rotas.size()) {
            System.out.println("❌ Opção inválida!");
            return;
        }

        System.out.println("\nFuncionários disponíveis:");
        for (int i = 0; i < funcionarios.size(); i++) {
            System.out.println((i+1) + " - " + funcionarios.get(i).getNome());
        }

        int opcaoFunc = lerInteiro("Escolha o funcionário: ");

        if (opcaoFunc < 1 || opcaoFunc > funcionarios.size()) {
            System.out.println("❌ Opção inválida!");
            return;
        }

        rotas.get(opcaoRota - 1).adicionarFuncionario(funcionarios.get(opcaoFunc - 1));
        salvarDados(); // Salva automaticamente após adicionar
    }

    private static void listarMotoristas() {
        System.out.println("\n--- LISTA DE MOTORISTAS ---");
        if (motoristas.isEmpty()) {
            System.out.println("Nenhum motorista cadastrado.");
            return;
        }

        for (Motorista m : motoristas) {
            m.exibirInfo();
            System.out.println("---");
        }
    }

    private static void listarFuncionarios() {
        System.out.println("\n--- LISTA DE FUNCIONÁRIOS ---");
        if (funcionarios.isEmpty()) {
            System.out.println("Nenhum funcionário cadastrado.");
            return;
        }

        for (Funcionario f : funcionarios) {
            f.exibirInfo();
            System.out.println("---");
        }
    }

    private static void listarRotas() {
        System.out.println("\n--- LISTA DE ROTAS ---");
        if (rotas.isEmpty()) {
            System.out.println("Nenhuma rota cadastrada.");
            return;
        }

        for (Rota r : rotas) {
            System.out.println("🚌 " + r.getNome() + " | Horário: " + r.getHorarioSaida() +
                    " | Motorista: " + r.getMotorista().getNome());
            System.out.println("   Paradas: " + r.getQuantidadeParadas());
            System.out.println("   Funcionários: " + r.getQuantidadeFuncionarios());
        }
    }

    private static void exibirRotaDetalhada() {
        if (rotas.isEmpty()) {
            System.out.println("❌ Nenhuma rota cadastrada.");
            return;
        }

        System.out.println("\n--- EXIBIR ROTA DETALHADA ---");

        System.out.println("Rotas disponíveis:");
        for (int i = 0; i < rotas.size(); i++) {
            System.out.println((i+1) + " - " + rotas.get(i).getNome());
        }

        int opcao = lerInteiro("Escolha a rota: ");

        if (opcao < 1 || opcao > rotas.size()) {
            System.out.println("❌ Opção inválida!");
            return;
        }

        rotas.get(opcao - 1).exibirRota();
    }

    private static void carregarDadosExemplo() {
        // Criar motoristas exemplo
        Motorista m1 = new Motorista("Carlos Rota", "55555", "carlos@empresa.com",
                "12345678900", "Mercedes 2022", "Linha Leste");
        Motorista m2 = new Motorista("Ana Paula", "66666", "ana@empresa.com",
                "98765432100", "Volvo 2023", "Linha Oeste");
        motoristas.add(m1);
        motoristas.add(m2);

        // Criar funcionários exemplo
        Funcionario f1 = new Funcionario("João Silva", "12345", "joao@email",
                "Ponto da Praça", "07:30");
        Funcionario f2 = new Funcionario("Maria Souza", "67890", "maria@email",
                "Ponto do Centro", "08:15");
        Funcionario f3 = new Funcionario("José Santos", "11223", "jose@email",
                "Ponto do Shopping", "07:45");
        funcionarios.add(f1);
        funcionarios.add(f2);
        funcionarios.add(f3);

        // Criar rota exemplo
        try {
            Rota rota = new Rota("Linha Leste", "07:00", m1);
            rota.adicionarParada("Terminal Central");
            rota.adicionarParada("Shopping");
            rota.adicionarParada("Praça da Matriz");
            rota.adicionarParada("Empresa");
            rota.adicionarFuncionario(f1);
            rota.adicionarFuncionario(f2);
            rotas.add(rota);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro ao criar rota exemplo: " + e.getMessage());
        }

        System.out.println("📌 Dados de exemplo carregados com sucesso!");
    }
    private static void buscarFuncionariosPorRota() {
        if (rotas.isEmpty()) {
            System.out.println("❌ Nenhuma rota cadastrada.");
            return;
        }

        System.out.println("\n--- BUSCAR FUNCIONÁRIOS POR ROTA ---");

        System.out.println("Rotas disponíveis:");
        for (int i = 0; i < rotas.size(); i++) {
            System.out.println((i+1) + " - " + rotas.get(i).getNome() +
                    " (Motorista: " + rotas.get(i).getMotorista().getNome() + ")");
        }

        int opcao = lerInteiro("Escolha a rota: ");

        if (opcao < 1 || opcao > rotas.size()) {
            System.out.println("❌ Opção inválida!");
            return;
        }

        Rota rotaSelecionada = rotas.get(opcao - 1);

        if (rotaSelecionada.getQuantidadeFuncionarios() == 0) {
            System.out.println("⚠️ Nenhum funcionário cadastrado nesta rota.");
            return;
        }

        System.out.println("\n🚌 ROTA: " + rotaSelecionada.getNome());
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");

        // Listar funcionários numerados
        List<Funcionario> funcionariosDaRota = new ArrayList<>();
        for (Funcionario f : funcionarios) {
            // Verificar se o funcionário está nesta rota
            if (rotaSelecionada.contemFuncionario(f)) {
                funcionariosDaRota.add(f);
            }
        }

        for (int i = 0; i < funcionariosDaRota.size(); i++) {
            Funcionario f = funcionariosDaRota.get(i);
            System.out.println((i+1) + " - " + f.getNome() + " | Matrícula: " + f.getMatricula());
        }

        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");

        int escolha = lerInteiro("\nDigite o número do funcionário para ver o endereço (0 para voltar): ");

        if (escolha >= 1 && escolha <= funcionariosDaRota.size()) {
            Funcionario f = funcionariosDaRota.get(escolha - 1);
            System.out.println("\n📋 DETALHES DO FUNCIONÁRIO:");
            System.out.println("   Nome: " + f.getNome());
            System.out.println("   Matrícula: " + f.getMatricula());
            System.out.println("   Email: " + f.getEmail());
            System.out.println("   Ponto de embarque: " + f.getPontoEmbarque());
            System.out.println("   Horário: " + f.getHorario());
            System.out.println("   Endereço cadastrado: " + f.getPontoEmbarque());
        } else if (escolha != 0) {
            System.out.println("❌ Opção inválida!");
        }
    }

    private static void buscarFuncionarioPorMatricula() {
        if (funcionarios.isEmpty()) {
            System.out.println("❌ Nenhum funcionário cadastrado.");
            return;
        }

        System.out.println("\n--- BUSCAR FUNCIONÁRIO POR MATRÍCULA ---");

        System.out.print("Digite a matrícula do funcionário: ");
        String matricula = scanner.nextLine();

        Funcionario encontrado = null;

        for (Funcionario f : funcionarios) {
            if (f.getMatricula().equals(matricula)) {
                encontrado = f;
                break;
            }
        }

        if (encontrado != null) {
            System.out.println("\n✅ FUNCIONÁRIO ENCONTRADO!");
            System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
            System.out.println("📋 DETALHES COMPLETOS:");
            System.out.println("   Nome: " + encontrado.getNome());
            System.out.println("   Matrícula: " + encontrado.getMatricula());
            System.out.println("   Email: " + encontrado.getEmail());
            System.out.println("   Ponto de embarque: " + encontrado.getPontoEmbarque());
            System.out.println("   Horário: " + encontrado.getHorario());
            System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");

            // Mostrar em qual rota esse funcionário está
            System.out.println("\n🚌 ROTAS QUE ESTE FUNCIONÁRIO PARTICIPA:");
            boolean encontrouRota = false;
            for (Rota r : rotas) {
                if (r.contemFuncionario(encontrado)) {
                    System.out.println("   - " + r.getNome() + " (Motorista: " + r.getMotorista().getNome() + ")");
                    encontrouRota = true;
                }
            }
            if (!encontrouRota) {
                System.out.println("   ⚠️ Este funcionário não está alocado em nenhuma rota ainda.");
            }
        } else {
            System.out.println("❌ Nenhum funcionário encontrado com a matrícula: " + matricula);
        }
    }
    private static int lerInteiro(String mensagem) {
        System.out.print(mensagem);
        while (!scanner.hasNextInt()) {
            System.out.print("❌ Digite um número válido: ");
            scanner.next();
        }
        int valor = scanner.nextInt();
        scanner.nextLine();
        return valor;
    }
}