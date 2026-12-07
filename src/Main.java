package src;

import java.util.Scanner; // Importando a classe Scanner para leitura de dados do usuário

public class Main {

    private static int lerInteiro(Scanner scanner) {
    while (!scanner.hasNextInt()) {
        System.out.println("Entrada inválida! Digite um número inteiro.");
        scanner.nextLine();
    }

    int numero = scanner.nextInt();
    scanner.nextLine();

    return numero;
}
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        PessoaService pessoaService = new PessoaService();

        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n================================");
            System.out.println("        Sistema Cadastral");
            System.out.println("================================");

            System.out.println("1. Cadastrar Pessoa");
            System.out.println("2. Listar Pessoas");
            System.out.println("3. Buscar Pessoa");
            System.out.println("4. Remover Pessoa");
            System.out.println("5. Atualizar Pessoa");
            System.out.println("0. Sair");
            System.out.println("================================");

            System.out.print("Escolha uma opção: ");
            opcao = lerInteiro(scanner);// Consumir a quebra de linha após a leitura do inteiro

            switch (opcao) {
                case 1:

                    Pessoa pessoa = new Pessoa();
                    System.out.println("\nCadastro de Pessoa");

                    System.out.print("Digite o nome: ");
                    String nome = scanner.nextLine();
                    while (nome.trim().isEmpty()) {
                        System.out.println("Nome não pode ser vazio. Digite novamente: ");
                        System.out.print("Digite o nome: ");
                        nome = scanner.nextLine();
                    }
                    pessoa.setNome(nome);

                    System.out.print("Digite o CPF: ");
                    String cpf = scanner.nextLine();
                    while (!CpfValidator.validar(cpf)) {
                        System.out.println("CPF inválido. Digite novamente: ");
                        System.out.print("Digite o CPF: ");
                        cpf = scanner.nextLine();
                    }
                    pessoa.setCpf(cpf);

                    System.out.print("Digite a idade: ");
                    // int idade = scanner.nextInt();
                    // scanner.nextLine(); // Consumir a quebra de linha após a leitura do inteiro
                    int idade = lerInteiro(scanner);
                    while (idade <= 0 || idade > 120) {
                        System.out.println("Idade inválida. Digite novamente: ");
                        System.out.print("Digite a idade: ");
                        idade = lerInteiro(scanner);
                    }
                    pessoa.setIdade(idade);
                    
                    System.out.print("Digite o email: ");
                    pessoa.setEmail(scanner.nextLine());

                    System.out.print("Digite o telefone: ");
                    pessoa.setTelefone(scanner.nextLine());
                    boolean cadastrado = pessoaService.cadastrar(pessoa);

                    if (cadastrado) {
                        System.out.println("Pessoa cadastrada com sucesso!");
                    } else {
                        System.out.println("Não foi possível cadastrar a pessoa.");
                    }
                    break;

                case 2:
                    System.out.println("\nLista de Pessoas Cadastradas");
                    pessoaService.listar();

                    break;

                case 3:
                    System.out.println("\nBuscar Pessoa");

                    System.out.print("Digite o CPF da pessoa que deseja buscar: ");
                    String cpfBusca = scanner.nextLine();
                    Pessoa pessoaEncontrada = pessoaService.buscarPorCpf(cpfBusca);

                    if (pessoaEncontrada != null) {

                        System.out.println("\nPessoa encontrada:");
                        System.out.println("Nome: " + pessoaEncontrada.getNome());
                        System.out.println("CPF: " + pessoaEncontrada.getCpf());
                        System.out.println("Idade: " + pessoaEncontrada.getIdade());
                        System.out.println("Email: " + pessoaEncontrada.getEmail());
                        System.out.println("Telefone: " + pessoaEncontrada.getTelefone());

                        break; // Sai do loop após encontrar a pessoa
                    }

                    else {
                        System.out.println("\nPessoa não encontrada.");
                    }
                    break;

                case 4:

                    System.out.println("\nRemover Pessoa");

                    System.out.print("Digite o CPF da pessoa que deseja remover: ");
                    String cpfRemover = scanner.nextLine();
                    boolean pessoaRemovida = pessoaService.removerPorCpf(cpfRemover);
                    if (pessoaRemovida) {
                        System.out.println("\nPessoa removida com sucesso!");
                    } else {
                        System.out.println("\nPessoa não encontrada.");
                    }
                    break;

                case 5:
                    System.out.println("\nAtualizar Pessoa");

                    System.out.print("Digite o CPF da pessoa que deseja atualizar: ");
                    String cpfAtualizar = scanner.nextLine();

                    Pessoa pessoaParaAtualizar = pessoaService.buscarPorCpf(cpfAtualizar);

                    if (pessoaParaAtualizar != null) {

                        Pessoa pessoaAtualizada = new Pessoa();

                        System.out.println("\nPessoa encontrada. Digite os novos dados:");

                        System.out.print("Digite o novo nome: ");
                        pessoaAtualizada.setNome(scanner.nextLine());

                        System.out.print("Digite o novo CPF: ");
                        pessoaAtualizada.setCpf(scanner.nextLine());

                        System.out.print("Digite a nova idade: ");
                        pessoaAtualizada.setIdade(lerInteiro(scanner));

                        System.out.print("Digite o novo email: ");
                        pessoaAtualizada.setEmail(scanner.nextLine());

                        System.out.print("Digite o novo telefone: ");
                        pessoaAtualizada.setTelefone(scanner.nextLine());

                        boolean atualizada = pessoaService.atualizarPorCpf(
                                cpfAtualizar,
                                pessoaAtualizada);
                                

                       if (atualizada) {
    System.out.println("\nPessoa atualizada com sucesso!");
} else {
    System.out.println("\nNão foi possível atualizar a pessoa. Verifique os dados informados e se o CPF não está cadastrado para outra pessoa.");
}
                    } else {
                        System.out.println("\nPessoa não encontrada.");
                    }
                    break;
case 0:
    System.out.println("\nEncerrando o Sistema Cadastral...");
    break;

default:
    System.out.println("Opção inválida. Tente novamente.");
            }

        }
        scanner.close(); // Fechando o scanner para liberar recursos

    }
    
}