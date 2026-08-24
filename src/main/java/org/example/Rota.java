package org.example;

import java.util.ArrayList;
import java.util.List;

public class Rota {
    private String nome;
    private String horarioSaida;
    private Motorista motorista;
    private List<String> paradas;
    private List<Funcionario> funcionarios;

    // CONSTRUTOR COM VALIDAÇÕES (Melhoria 1)
    public Rota(String nome, String horarioSaida, Motorista motorista) {
        // Validação do nome
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("ERRO: Nome da rota não pode ser vazio");
        }

        // Validação do horário
        if (horarioSaida == null || horarioSaida.trim().isEmpty()) {
            throw new IllegalArgumentException("ERRO: Horário de saída não pode ser vazio");
        }

        // Validação do motorista
        if (motorista == null) {
            throw new IllegalArgumentException("ERRO: Motorista não pode ser nulo");
        }

        // Se passou pelas validações, cria a rota
        this.nome = nome;
        this.horarioSaida = horarioSaida;
        this.motorista = motorista;
        this.paradas = new ArrayList<>();
        this.funcionarios = new ArrayList<>();
    }

    // MÉTODOS
    public void adicionarParada(String parada) {
        if (parada == null || parada.trim().isEmpty()) {
            System.out.println("❌ Erro: Parada não pode ser vazia");
            return;
        }
        if (paradas.contains(parada)) {
            System.out.println("⚠️ Parada já existe na rota");
            return;
        }
        paradas.add(parada);
        System.out.println("✅ Parada adicionada: " + parada);
    }

    public void adicionarFuncionario(Funcionario funcionario) {
        if (funcionario == null) {
            System.out.println("❌ Erro: Funcionário não pode ser nulo");
            return;
        }
        if (funcionarios.contains(funcionario)) {
            System.out.println("⚠️ Funcionário já está na rota");
            return;
        }
        funcionarios.add(funcionario);
        System.out.println("✅ Funcionário " + funcionario.getNome() + " adicionado à rota");
    }

    public void exibirRota() {
        System.out.println("\n🚌 ===== ROTA: " + nome + " =====");
        System.out.println("Horário de saída: " + horarioSaida);
        System.out.println("Motorista: " + motorista.getNome() + " (CNH: " + motorista.getCnh() + ")");

        System.out.println("\n📌 Paradas:");
        if (paradas.isEmpty()) {
            System.out.println("   Nenhuma parada cadastrada");
        } else {
            for (int i = 0; i < paradas.size(); i++) {
                System.out.println("   " + (i+1) + ". " + paradas.get(i));
            }
        }

        System.out.println("\n👥 Funcionários (" + funcionarios.size() + "):");
        if (funcionarios.isEmpty()) {
            System.out.println("   Nenhum funcionário na rota");
        } else {
            for (Funcionario f : funcionarios) {
                System.out.println("   - " + f.getNome() + " (Ponto: " + f.getPontoEmbarque() + ")");
            }
        }
        System.out.println("========================\n");
    }

    // Getters
    public String getNome() {
        return nome;
    }

    public Motorista getMotorista() {
        return motorista;
    }

    // ⬇️ NOVOS GETTERS ⬇️
    public String getHorarioSaida() {
        return horarioSaida;
    }

    public int getQuantidadeParadas() {
        return paradas.size();
    }

    public int getQuantidadeFuncionarios() {
        return funcionarios.size();
    }
    public boolean contemFuncionario(Funcionario funcionario) {
        return funcionarios.contains(funcionario);
    }
}