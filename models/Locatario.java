package Trabalho.models;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Locatario extends Pessoa { 
    private LocalDate dataInicialAluguel;
    private LocalDate dataFinalAluguel;
    List<Veiculo> veiculos = new ArrayList<>();

    @Override
    public void exibirDados() {
        super.exibirDados();
        System.out.println("Data Inicial do Aluguel: " + dataInicialAluguel);
        System.out.println("Data Final do Aluguel: " + dataFinalAluguel);
        System.out.println("Veículos do Locatário:");
        for (Veiculo veiculo : veiculos) {
            System.out.println("Modelo: " + veiculo.getModelo());
            System.out.println("Marca: " + veiculo.getMarca());
            System.out.println("Placa: " + veiculo.getPlaca());
            System.out.println("Tipo de Veículo: " + veiculo.gettipoVeiculo());
            System.out.println("-------------------------");
        }
    }

    public List<Veiculo> getVeiculos() {
    return veiculos;
}
    public void adicionarVeiculo(Veiculo veiculo) {
        veiculos.add(veiculo);
    }
    public Locatario(String nome, String CPF, String telefone, String email) {
        super(nome, CPF, telefone, email);
    }
    public LocalDate getDataInicialAluguel() {
        return dataInicialAluguel;
    }
    public void setDataInicialAluguel(LocalDate dataInicialAluguel) {
        this.dataInicialAluguel = dataInicialAluguel;
    }
    public LocalDate getDataFinalAluguel() {
        return dataFinalAluguel;
    }
    public void setDataFinalAluguel(LocalDate dataFinalAluguel) {
        this.dataFinalAluguel = dataFinalAluguel;
    }
} 

