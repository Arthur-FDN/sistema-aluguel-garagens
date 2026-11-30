package Trabalho.models;

public class Veiculo {
    private String modelo;
    private String marca;
    private String placa;
    private String tipoVeiculo;

    public String gettipoVeiculo() {
        return tipoVeiculo;
    }
    public void settipoVeiculo(String tipoVeiculo) {
        this.tipoVeiculo = tipoVeiculo;
    }
    public String getModelo() {
        return modelo;
    }
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    public String getMarca() {
        return marca;
    }
    public void setMarca(String marca) {
        this.marca = marca;
    }
    public String getPlaca() {
        return placa;
    }
    public void setPlaca(String placa) {
        this.placa = placa;
    }
    public Veiculo(String modelo, String marca, String placa, String tipoVeiculo) {
        this.modelo = modelo;
        this.marca = marca;
        this.placa = placa;
        this.tipoVeiculo = tipoVeiculo;
    }
}
