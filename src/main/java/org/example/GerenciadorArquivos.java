package org.example;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.io.*;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class GerenciadorArquivos {

    private static final String PASTA_DADOS = "./dados/";
    private static final String ARQUIVO_MOTORISTAS = PASTA_DADOS + "motoristas.json";
    private static final String ARQUIVO_FUNCIONARIOS = PASTA_DADOS + "funcionarios.json";
    private static final String ARQUIVO_ROTAS = PASTA_DADOS + "rotas.json";

    private static Gson gson = new GsonBuilder().setPrettyPrinting().create();

    // Criar pasta se não existir
    static {
        File pasta = new File(PASTA_DADOS);
        if (!pasta.exists()) {
            pasta.mkdirs();
        }
    }

    // ========== MOTORISTAS ==========
    public static void salvarMotoristas(List<Motorista> motoristas) {
        try (Writer writer = new FileWriter(ARQUIVO_MOTORISTAS)) {
            gson.toJson(motoristas, writer);
            System.out.println("✅ Motoristas salvos com sucesso!");
        } catch (IOException e) {
            System.out.println("❌ Erro ao salvar motoristas: " + e.getMessage());
        }
    }

    public static List<Motorista> carregarMotoristas() {
        File arquivo = new File(ARQUIVO_MOTORISTAS);
        if (!arquivo.exists()) {
            return new ArrayList<>();
        }

        try (Reader reader = new FileReader(ARQUIVO_MOTORISTAS)) {
            Type tipo = new TypeToken<List<Motorista>>(){}.getType();
            List<Motorista> motoristas = gson.fromJson(reader, tipo);
            System.out.println("📂 Motoristas carregados: " + (motoristas != null ? motoristas.size() : 0));
            return motoristas != null ? motoristas : new ArrayList<>();
        } catch (IOException e) {
            System.out.println("❌ Erro ao carregar motoristas: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    // ========== FUNCIONÁRIOS ==========
    public static void salvarFuncionarios(List<Funcionario> funcionarios) {
        try (Writer writer = new FileWriter(ARQUIVO_FUNCIONARIOS)) {
            gson.toJson(funcionarios, writer);
            System.out.println("✅ Funcionários salvos com sucesso!");
        } catch (IOException e) {
            System.out.println("❌ Erro ao salvar funcionários: " + e.getMessage());
        }
    }

    public static List<Funcionario> carregarFuncionarios() {
        File arquivo = new File(ARQUIVO_FUNCIONARIOS);
        if (!arquivo.exists()) {
            return new ArrayList<>();
        }

        try (Reader reader = new FileReader(ARQUIVO_FUNCIONARIOS)) {
            Type tipo = new TypeToken<List<Funcionario>>(){}.getType();
            List<Funcionario> funcionarios = gson.fromJson(reader, tipo);
            System.out.println("📂 Funcionários carregados: " + (funcionarios != null ? funcionarios.size() : 0));
            return funcionarios != null ? funcionarios : new ArrayList<>();
        } catch (IOException e) {
            System.out.println("❌ Erro ao carregar funcionários: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    // ========== ROTAS ==========
    public static void salvarRotas(List<Rota> rotas) {
        try (Writer writer = new FileWriter(ARQUIVO_ROTAS)) {
            gson.toJson(rotas, writer);
            System.out.println("✅ Rotas salvas com sucesso!");
        } catch (IOException e) {
            System.out.println("❌ Erro ao salvar rotas: " + e.getMessage());
        }
    }

    public static List<Rota> carregarRotas() {
        File arquivo = new File(ARQUIVO_ROTAS);
        if (!arquivo.exists()) {
            return new ArrayList<>();
        }

        try (Reader reader = new FileReader(ARQUIVO_ROTAS)) {
            Type tipo = new TypeToken<List<Rota>>(){}.getType();
            List<Rota> rotas = gson.fromJson(reader, tipo);
            System.out.println("📂 Rotas carregadas: " + (rotas != null ? rotas.size() : 0));
            return rotas != null ? rotas : new ArrayList<>();
        } catch (IOException e) {
            System.out.println("❌ Erro ao carregar rotas: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}
