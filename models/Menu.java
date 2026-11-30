package Trabalho.models;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Menu {
    Scanner Cadastro = new Scanner(System.in);
    List<Locador> locadorList = new ArrayList<>();
    List<Locatario> locatarioList = new ArrayList<>();
    List<Garagem> ordemPrecoList = new ArrayList<>();

    // Lê um número inteiro. Se o usuário digitar texto, avisa e pede de novo.
    private int lerInteiro() {
        while (!Cadastro.hasNextInt()) {
            Cadastro.nextLine();
            System.out.println("Entrada inválida. Digite um número inteiro:");
        }
        int valor = Cadastro.nextInt();
        Cadastro.nextLine();
        return valor;
    }

    // Lê um número decimal. Se o usuário digitar texto, avisa e pede de novo.
    private double lerDouble() {
        while (!Cadastro.hasNextDouble()) {
            Cadastro.nextLine();
            System.out.println("Entrada inválida. Digite um valor numérico (exemplo: 50.00):");
        }
        double valor = Cadastro.nextDouble();
        Cadastro.nextLine();
        return valor;
    }

    // Lê a confirmação até receber S ou N.
    private String lerConfirmacao() {
        while (true) {
            String resposta = Cadastro.nextLine().trim();
            if (resposta.equalsIgnoreCase("S") || resposta.equalsIgnoreCase("N")) {
                return resposta.toUpperCase();
            }
            System.out.println("Resposta inválida. Digite S para confirmar ou N para cancelar:");
        }
    }

    // Lê a opção de cancelamento até receber 0 ou 1.
    private int lerOpcaoCancelamento() {
        while (true) {
            int opcao = lerInteiro();
            if (opcao == 0 || opcao == 1) {
                return opcao;
            }
            System.out.println("Opção inválida. Digite 0 para voltar ao menu principal ou 1 para escolher outra garagem:");
        }
    }

    public void exibirMenu() {
        System.out.println("Bem-vindo ao sistema de aluguel de garagens!");
        boolean sair = false;
        while (!sair) {
            System.out.println("Escolha uma opção:");
            System.out.println("1 - Cadastrar Locador");
            System.out.println("2 - Cadastrar Locatário");
            System.out.println("3 - Excluir cadastro de Locador");
            System.out.println("4 - Excluir cadastro de Locatário");
            System.out.println("5 - exibir meu cadastro de Locador");
            System.out.println("6 - exibir meu cadastro de Locatário");
            System.out.println("7 - Sair");
            int opcao = lerInteiro();
            switch (opcao) {
                case 1:
                    cadastroLocador();
                    break;
                case 2:
                    cadastroLocatario();
                    break;
                case 3:
                    excluirCadastroLocador();
                    break;
                case 4:
                    excluirCadastroLocatario();
                    break;
                case 5:
                    exibirCadastroLocador();
                    break;
                case 6:
                    exibirCadastroLocatario();
                    break;
                case 7:
                    System.out.println("Sistema finalizado.");
                    sair = true;
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
                    break;
            }
        }
    }

    public void cadastroLocador() {
        System.out.println("Digite seu CPF (000.000.000-00):");
        String CPF = Cadastro.nextLine();
        if (verificarCadastroLocador(CPF)) {
            return;
        }
        System.out.println("Digite seu nome:");
        String nome = Cadastro.nextLine();
        System.out.println("Digite seu telefone (00) 00000-0000:");
        String Telefone = Cadastro.nextLine();
        System.out.println("Digite seu e-mail (exemplo@dominio.com):");
        String Email = Cadastro.nextLine();
        Locador locador = new Locador(nome, CPF, Telefone, Email);
        locadorList.add(locador);
        cadastroGaragens(locador);
    }

    public void cadastroGaragens(Locador locador) {
        System.out.println("Qual a quantidade de garagens que deseja alugar?");
        int quantidadeGaragens = lerInteiro();
        for (int i = 0; i < quantidadeGaragens; i++) {
            System.out.println("Qual o endereco da " + (i + 1) + "ª garagem que deseja alugar?");
            String endereco = Cadastro.nextLine();
            System.out.println("Qual o valor da diaria em R$? (Exemplo: 50.00)");
            double valorDiaria = lerDouble();
            System.out.println("Quantas vagas essa garagem tem disponíveis para alugar?");
            int disponibilidade = lerInteiro();
            System.out.println("Qual o tipo de veículo que essa garagem aceita?\n1 - Carro\n2 - Moto\n3 - Caminhão\n4 - Todos\nDigite o número correspondente ao tipo de veículo:");
            int tipoAceito = lerInteiro();
            while (tipoAceito < 1 || tipoAceito > 4) {
                System.out.println("Tipo de veículo inválido. Por favor, insira um valor entre 1 e 4.");
                tipoAceito = lerInteiro();
            }
            String tipoVeiculo = "";
            if (tipoAceito == 1) {
                tipoVeiculo = "Carro";
            } else if (tipoAceito == 2) {
                tipoVeiculo = "Moto";
            } else if (tipoAceito == 3) {
                tipoVeiculo = "Caminhão";
            } else if (tipoAceito == 4) {
                tipoVeiculo = "carro, moto e caminhão";
            }
            while (true) {
                System.out.println("Digite a data inicial da disponibilidade (dd/MM/yyyy):");
                try {
                    LocalDate dataInicial = LocalDate.parse(Cadastro.nextLine(), DateTimeFormatter.ofPattern("dd/MM/yyyy"));
                    if (dataInicial.isBefore(LocalDate.now())) {
                        System.out.println("Data inválida. A data inicial não pode ser anterior à data atual.");
                        continue;
                    }
                    if (dataInicial.isAfter(LocalDate.now().plusYears(1))) {
                        System.out.println("Data inválida. A data inicial não pode ser posterior a um ano a partir da data atual.");
                        continue;
                    }
                    System.out.println("Digite a data final da disponibilidade (dd/MM/yyyy):");
                    LocalDate dataFinal = LocalDate.parse(Cadastro.nextLine(), DateTimeFormatter.ofPattern("dd/MM/yyyy"));
                    if (dataFinal.isBefore(dataInicial)) {
                        System.out.println("Data inválida. A data final não pode ser anterior à data inicial.");
                        continue;
                    }
                    if (dataFinal.isAfter(dataInicial.plusYears(1))) {
                        System.out.println("Data inválida. A data final não pode ser posterior a um ano a partir da data inicial.");
                        continue;
                    }
                    Garagem garagem = new Garagem(endereco, valorDiaria, disponibilidade, dataInicial, dataFinal, tipoVeiculo, "Disponivel");
                    locador.adicionarGaragem(garagem);
                    break;
                } catch (Exception e) {
                    System.out.println("Formato de data inválido. Por favor, insira a data no formato dd/MM/yyyy.");
                }
            }
        }
        System.out.println("Cadastro realizado com sucesso!");
    }

    public void cadastroLocatario() {
        System.out.println("Digite seu CPF (000.000.000-00):");
        String CPF = Cadastro.nextLine();
        if (verificarCadastroLocatario(CPF)) {
            return;
        }
        System.out.println("Digite seu nome:");
        String nome = Cadastro.nextLine();
        System.out.println("Digite seu telefone (00) 00000-0000:");
        String Telefone = Cadastro.nextLine();
        System.out.println("Digite seu e-mail (exemplo@dominio.com):");
        String Email = Cadastro.nextLine();
        Locatario locatario = new Locatario(nome, CPF, Telefone, Email);
        cadastroVeiculo(locatario);
    }

    public void cadastroVeiculo(Locatario locatario) {
        String resposta;
        do {
            String tipoVeiculo = tipoVeiculoLocatario(locatario);
            dadosVeiculoLocatario(locatario, tipoVeiculo);
            System.out.println("Você tem mais algum tipo de veículo? (S/N)");
            resposta = Cadastro.nextLine();
        } while (resposta.equalsIgnoreCase("S"));
        cadastrosDataLocatario(locatario);
    }

    public void dadosVeiculoLocatario(Locatario locatario, String tipoVeiculo) {
        System.out.println("Digite o modelo do veículo:");
        String modelo = Cadastro.nextLine();
        System.out.println("Digite a marca do veículo:");
        String marca = Cadastro.nextLine();
        System.out.println("Digite a placa do veículo (ABC-1234):");
        String placa = Cadastro.nextLine();
        Veiculo veiculo = new Veiculo(modelo, marca, placa, tipoVeiculo);
        locatario.adicionarVeiculo(veiculo);
    }

    public String tipoVeiculoLocatario(Locatario locatario) {
        System.out.println("Qual o tipo de veículo que você possui?\n1 - Carro\n2 - Moto\n3 - Caminhão\nDigite o número correspondente ao tipo de veículo:");
        int tipoAceito = lerInteiro();
        while (tipoAceito < 1 || tipoAceito > 3) {
            System.out.println("Tipo de veículo inválido. Por favor, insira um valor entre 1 e 3.");
            tipoAceito = lerInteiro();
        }
        String tipoVeiculo = "";
        if (tipoAceito == 1) {
            tipoVeiculo = "Carro";
        } else if (tipoAceito == 2) {
            tipoVeiculo = "Moto";
        } else if (tipoAceito == 3) {
            tipoVeiculo = "Caminhão";
        }
        return tipoVeiculo;
    }

    public void cadastrosDataLocatario(Locatario locatario) {
        while (true) {
            try {
                System.out.println("Digite a data inicial do aluguel (dd/MM/yyyy):");
                LocalDate dataInicialAluguel = LocalDate.parse(Cadastro.nextLine(), DateTimeFormatter.ofPattern("dd/MM/yyyy"));
                if (dataInicialAluguel.isBefore(LocalDate.now())) {
                    System.out.println("Data inválida. A data inicial do aluguel não pode ser anterior à data atual.");
                    continue;
                }
                if (dataInicialAluguel.isAfter(LocalDate.now().plusYears(1))) {
                    System.out.println("Data inválida. A data inicial do aluguel não pode ser posterior a um ano a partir da data atual.");
                    continue;
                }
                System.out.println("Digite a data final do aluguel (dd/MM/yyyy):");
                LocalDate dataFinalAluguel = LocalDate.parse(Cadastro.nextLine(), DateTimeFormatter.ofPattern("dd/MM/yyyy"));
                if (dataFinalAluguel.isBefore(dataInicialAluguel)) {
                    System.out.println("Data inválida. A data final do aluguel não pode ser anterior à data inicial do aluguel.");
                    continue;
                }
                if (dataFinalAluguel.isAfter(dataInicialAluguel.plusYears(1))) {
                    System.out.println("Data inválida. A data final do aluguel não pode ser posterior a um ano a partir da data inicial do aluguel.");
                    continue;
                }
                locatario.setDataInicialAluguel(dataInicialAluguel);
                locatario.setDataFinalAluguel(dataFinalAluguel);
                break;
            } catch (Exception e) {
                System.out.println("Formato de data inválido. Por favor, insira a data no formato dd/MM/yyyy.");
            }
        }
        System.out.println("Cadastro realizado com sucesso!");
        locatarioList.add(locatario);
        validacaoGaragens(locatario);
    }

    public void validacaoGaragens(Locatario locatario) {
        ordemPrecoList.clear();
        int encontradas = 0;
        for (Locador locador : locadorList) {
            for (Garagem garagem : locador.garagens) {
                for (Veiculo veiculo : locatario.getVeiculos()) {
                    boolean disponivel = garagem.getStatus().equals("Disponivel");
                    boolean tipoCompativel = garagem.gettipoVeiculo().equals("carro, moto e caminhão")
                            || garagem.gettipoVeiculo().equals(veiculo.gettipoVeiculo());
                    boolean periodoCoberto = !locatario.getDataInicialAluguel().isBefore(garagem.getDataInicial())
                            && !locatario.getDataFinalAluguel().isAfter(garagem.getDataFinal());
                    if (disponivel && tipoCompativel && periodoCoberto) {
                        ordemPrecoList.add(garagem);
                        break;
                    }
                }
            }
        }
        ordemPrecoList.sort(Comparator.comparing(Garagem::getValor));
        for (Garagem garagem : ordemPrecoList) {
            System.out.println("Garagem disponível encontrada para o seu perfil:");
            System.out.println("Endereço: " + garagem.getEndereco());
            System.out.println("Valor da diária: R$" + garagem.getValor());
            System.out.println("Disponibilidade: " + garagem.getDisponibilidade() + " vagas");
            System.out.println("Tipo de veículo aceito: " + garagem.gettipoVeiculo());
            System.out.println("Período disponível: " + garagem.getDataInicial() + " a " + garagem.getDataFinal());
            System.out.println("Valor a pagar pelo período: R$" + (garagem.getValor() * ((locatario.getDataFinalAluguel().toEpochDay() - locatario.getDataInicialAluguel().toEpochDay()) + 1)));
            System.out.println("-------------------------");
            encontradas++;
        }
        if (encontradas == 0) {
            System.out.println("\nNenhuma garagem disponível para o seu perfil no momento.\n");
            return;
        }

        boolean finalizado = false;
        while (!finalizado) {
            System.out.println("Escolha a garagem que deseja alugar:");
            for (int i = 0; i < ordemPrecoList.size(); i++) {
                System.out.println((i + 1) + " - " + ordemPrecoList.get(i).getEndereco());
            }
            System.out.println("Digite o número correspondente à garagem que deseja alugar:");
            int escolha = lerInteiro();
            if (escolha < 1 || escolha > ordemPrecoList.size()) {
                System.out.println("Opção inválida. Por favor, escolha um número válido.");
                continue;
            }
            Garagem garagemEscolhida = ordemPrecoList.get(escolha - 1);
            System.out.println("Você escolheu a garagem localizada em: " + garagemEscolhida.getEndereco());
            System.out.println("Valor total a pagar pelo período: R$" + (garagemEscolhida.getValor() * ((locatario.getDataFinalAluguel().toEpochDay() - locatario.getDataInicialAluguel().toEpochDay()) + 1)));
            System.out.println("Deseja confirmar o aluguel? (S/N)");
            String confirmacao = lerConfirmacao();
            if (confirmacao.equals("S")) {
                System.out.println("Aluguel confirmado! Obrigado por utilizar nosso sistema.");
                garagemEscolhida.setStatus("Ocupada");
                finalizado = true;
            } else {
                System.out.println("Aluguel cancelado. Você pode escolher outra garagem ou sair do sistema.");
                System.out.println("Digite 0 para voltar ao menu principal ou 1 para escolher outra garagem:");
                int opcao = lerOpcaoCancelamento();
                if (opcao == 0) {
                    finalizado = true;
                }
            }
        }
    }

    public boolean verificarCadastroLocador(String CPF) {
        for (Locador locador : locadorList) {
            if (locador.getCPF().equals(CPF)) {
                System.out.println("Locador já cadastrado: " + locador.getNome());
                return true;
            }
        }
        return false;
    }

    public boolean verificarCadastroLocatario(String CPF) {
        for (Locatario locatario : locatarioList) {
            if (locatario.getCPF().equals(CPF)) {
                System.out.println("Locatário já cadastrado: " + locatario.getNome());
                return true;
            }
        }
        return false;
    }

    public void excluirCadastroLocador() {
        System.out.println("Digite o CPF do locador que deseja excluir:");
        String CPF = Cadastro.nextLine();
        for (int i = 0; i < locadorList.size(); i++) {
            if (locadorList.get(i).getCPF().equals(CPF)) {
                locadorList.remove(i);
                System.out.println("Cadastro do locador excluído com sucesso.");
                return;
            }
        }
        System.out.println("Locador não encontrado.");
    }

    public void excluirCadastroLocatario() {
        System.out.println("Digite o CPF do locatário que deseja excluir:");
        String CPF = Cadastro.nextLine();
        for (int i = 0; i < locatarioList.size(); i++) {
            if (locatarioList.get(i).getCPF().equals(CPF)) {
                locatarioList.remove(i);
                System.out.println("Cadastro do locatário excluído com sucesso.");
                return;
            }
        }
        System.out.println("Locatário não encontrado.");
    }

    public void exibirCadastroLocador() {
        System.out.println("Digite o CPF do locador que deseja exibir:");
        String CPF = Cadastro.nextLine();
        for (Locador locador : locadorList) {
            if (locador.getCPF().equals(CPF)) {
                locador.exibirDados();
                return;
            }
        }
        System.out.println("Locador não encontrado.");
    }

    public void exibirCadastroLocatario() {
        System.out.println("Digite o CPF do locatário que deseja exibir:");
        String CPF = Cadastro.nextLine();
        for (Locatario locatario : locatarioList) {
            if (locatario.getCPF().equals(CPF)) {
                locatario.exibirDados();
                return;
            }
        }
        System.out.println("Locatário não encontrado.");
    }
}