package Trabalho.models;

public class Pessoa {
    private String nome;
    private String CPF;
    private String telefone;
    private String email;

    public String getNome() {
        return nome;
    }
    public void setNome(String nome){
        this.nome=nome;
    }
    public String getCPF() {
        return CPF;
    }
    public void setCPF(String CPF){
        this.CPF=CPF;
    }
    public String getTelefone() {
        return telefone;
    }
    public void setTelefone(String telefone){
        this.telefone=telefone;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email){
        this.email=email;
    }
    public Pessoa (String nome, String CPF, String telefone, String email){
        this.nome=nome;
        this.CPF=CPF;
        this.telefone=telefone;
        this.email=email;
    }
    public void exibirDados() {
        System.out.println("Nome: " + nome);
        System.out.println("CPF: " + CPF);
        System.out.println("Telefone: " + telefone);
        System.out.println("Email: " + email);
    }
}

