# Sistema de Aluguel de Garagens

Sistema em Java para conectar locadores, que oferecem garagens, a locatários, que procuram um espaço para um período e tipo de veículo específicos.

## Funcionalidades

- Cadastro de locadores, com CPF único e cadastro de garagens
- Cadastro de locatários, com veículos e período desejado
- Busca de garagens compatíveis com o tipo de veículo e o período
- Ordenação das opções pelo menor valor da diária
- Cálculo do valor total do período, incluindo o primeiro e o último dia
- Contratação com marcação da garagem como ocupada
- Exclusão e exibição de cadastros pelo CPF

## Conceitos de Orientação a Objetos

- **Herança:** `Locador` e `Locatario` estendem `Pessoa`, reaproveitando nome, CPF, telefone e e-mail.
- **Polimorfismo:** o método `exibirDados()` é definido em `Pessoa` e sobrescrito em `Locador` e `Locatario`, que acrescentam suas próprias informações. Uma mesma chamada mostra o conteúdo correto para cada tipo.
- **Encapsulamento:** os atributos são privados, e o acesso acontece por métodos `get` e `set`.
- **Composição:** `Locador` guarda uma lista de `Garagem`, e `Locatario` guarda uma lista de `Veiculo`.

## Tecnologias

- Java
- Java Time API (`LocalDate`, `DateTimeFormatter`)
- Collections (`List`, `ArrayList`)

## Como executar

1. Clone o repositório:

   ```bash
   git clone https://github.com/seu-usuario/aluguel-garagens-java.git
   ```

2. Compile o projeto:

   ```bash
   javac -d out $(find src -name "*.java")
   ```

3. Execute a classe principal:

   ```bash
   java -cp out Trabalho.Program
   ```

## Estrutura do projeto

```
src/
└── Trabalho/
    ├── Program.java
    └── models/
        ├── Menu.java
        ├── Pessoa.java
        ├── Locador.java
        ├── Locatario.java
        ├── Garagem.java
        └── Veiculo.java
```

## Autores

- Arthur Fellipe
- Raissa Pinho
- Tiago de Assis
- Rafael Henrique

Disciplina: Algoritmos e Programação, UNA Barreiro.
