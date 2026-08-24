package org.example;

public class Funcionario extends Usuario {
    private String pontoEmbarque;
    private String horario;

    public Funcionario(String nome, String matricula, String email,
                       String pontoEmbarque, String horario) {
        super(nome, matricula, email);
        this.pontoEmbarque = pontoEmbarque;
        this.horario = horario;
    }

    public String getPontoEmbarque() {
        return pontoEmbarque;
    }

    public String getMatricula() {
        return super.getMatricula();  // ← usa o getter da classe pai
    }

    public String getEmail() {
        return super.getEmail();      // ← usa o getter da classe pai
    }

    public String getHorario() {
        return horario;
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Ponto: " + pontoEmbarque);
        System.out.println("Horário: " + horario);
    }
}