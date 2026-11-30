package Trabalho.models;
import java.util.ArrayList;
import java.util.List;

public class Locador extends Pessoa { 
    List<Garagem> garagens = new ArrayList<>();  
    public Locador(String nome, String CPF, String telefone, String email) {
        super(nome, CPF, telefone, email);
} 
public void adicionarGaragem(Garagem garagem) {
    garagens.add(garagem);
}
@Override
public void exibirDados() {
    super.exibirDados();
    System.out.println("Garagens do Locador:");
    for (Garagem garagem : garagens) {
        System.out.println("Endereço: " + garagem.getEndereco());
        System.out.println("Valor da diária: R$" + garagem.getValor());
        System.out.println("Disponibilidade: " + garagem.getDisponibilidade() + " vagas");
        System.out.println("Tipo de veículo aceito: " + garagem.gettipoVeiculo());
        System.out.println("Período disponível: " + garagem.getDataInicial() + " a " + garagem.getDataFinal());
        System.out.println("-------------------------");
    }
}
}



