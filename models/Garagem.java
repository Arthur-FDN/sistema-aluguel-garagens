package Trabalho.models;
import java.time.LocalDate;

public class Garagem {
    private String endereco;
    private double Valor;
    private int disponibilidade;
    private String tipoVeiculo;
    private LocalDate dataInicial;
    private LocalDate dataFinal;
    private String status;
    
    public String getStatus(){
        return status;
    }
    public void setStatus(String status){
        this.status = status;
    }
    public LocalDate getDataInicial() {
        return dataInicial;
    }
    public LocalDate getDataFinal() {
        return dataFinal;
    }
    public String getEndereco() {
        return endereco;
    }
    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }
    public double getValor() {
        return Valor;
    }
    public void setValor(double Valor) {
        this.Valor = Valor;
    }
    public int getDisponibilidade() {
        return disponibilidade;
    }
    public void setDisponibilidade(int disponibilidade) {
        this.disponibilidade = disponibilidade;
    }
    public String gettipoVeiculo() {
        return tipoVeiculo;
    }
    public void settipoVeiculo(String tipoVeiculo) {
        this.tipoVeiculo = tipoVeiculo;
    }
        public Garagem (String endereco, double Valor, int disponibilidade, LocalDate dataInicial, LocalDate dataFinal, String tipoVeiculo, String status){ {
            this.endereco = endereco;
            this.Valor = Valor;
            this.disponibilidade = disponibilidade;
            this.dataInicial = dataInicial;
            this.dataFinal = dataFinal;
            this.tipoVeiculo = tipoVeiculo;
            this.status = status;
        }
}
}
