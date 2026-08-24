package org.example;

public class Motorista extends Usuario {
    private String cnh;
    private String veiculo;
    private String rota; // por enquanto simples, depois vira objeto Rota

    public Motorista(String nome, String matricula, String email,
                     String cnh, String veiculo, String rota) {
        super(nome, matricula, email);
        this.cnh = cnh;
        this.veiculo = veiculo;
        this.rota = rota;
    }
    public String getCnh() {
        return cnh;
    }

    public String getVeiculo() {
        return veiculo;
    }

    public String getRota() {
        return rota;
    }
    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("CNH: " + cnh);
        System.out.println("Veículo: " + veiculo);
        System.out.println("Rota: " + rota);
    }

    // Método específico de motorista
    public void iniciarRota() {
        System.out.println("🚌 Motorista " + getNome() + " iniciou a rota " + rota);
    }
}