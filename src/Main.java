package src;

import java.util.Scanner; // Importando a classe Scanner para leitura de dados do usuário

public class Main {

    public static void main(String[] args) {

        System.out.println("Sistema Cadastral");
        System.out.println("=================");

        // ArrayList<Pessoa> pessoas = new ArrayList<>(); Lista para armazenar as
        // pessoas cadastradas(antes de utilizar o PessoaService)
        PessoaService pessoaService = new PessoaService(); // Criando uma instância do serviço de pessoas
        Scanner scanner = new Scanner(System.in);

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
            opcao = scanner.nextInt();
            scanner.nextLine(); // Consumir a quebra de linha após a leitura do inteiro

            switch (opcao) {
                case 1:

                    Pessoa pessoa = new Pessoa();
                    System.out.println("\nCadastro de Pessoa");

                    System.out.print("Digite o nome: ");
                    pessoa.setNome(scanner.nextLine());

                    System.out.print("Digite o CPF: ");
                    pessoa.setCpf(scanner.nextLine());

                    System.out.print("Digite a idade: ");
                    pessoa.setIdade(scanner.nextInt());
                    scanner.nextLine(); // Consumir a quebra de linha após a leitura do inteiro

                    System.out.print("Digite o email: ");
                    pessoa.setEmail(scanner.nextLine());

                    System.out.print("Digite o telefone: ");
                    pessoa.setTelefone(scanner.nextLine());

                    pessoaService.cadastrar(pessoa);
                    System.out.println("Pessoa cadastrada com sucesso!");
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
                        pessoaParaAtualizar.setNome(scanner.nextLine());

                        System.out.print("Digite o novo CPF: ");
                        pessoaParaAtualizar.setCpf(scanner.nextLine());

                        System.out.print("Digite a nova idade: ");
                        pessoaParaAtualizar.setIdade(scanner.nextInt());
                        scanner.nextLine(); // Consumir a quebra de linha após a leitura do inteiro

                        System.out.print("Digite o novo email: ");
                        pessoaParaAtualizar.setEmail(scanner.nextLine());

                        System.out.print("Digite o novo telefone: ");
                        pessoaParaAtualizar.setTelefone(scanner.nextLine());

                    }

                    boolean atualizada = pessoaService.atualizarPorCpf(cpfAtualizar, pessoaParaAtualizar);
                    if (atualizada) {

                        System.out.println("\nPessoa atualizada com sucesso!");
                    } else {
                        System.out.println("\nPessoa não encontrada.");
                    }
                    break;
                case 0:
                    System.out.println("Saindo do sistema...");
                    break;

                default:
                    System.out.println("Opção inválida. Tente novamente.");

            }
                scanner.close(); // Fechando o scanner para liberar recursos

        }
        
    }
}