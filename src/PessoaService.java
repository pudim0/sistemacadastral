package src;

import java.util.ArrayList;

public class PessoaService {

    private ArrayList<Pessoa> pessoas = new ArrayList<>();
    private PessoaRepository repository = new PessoaRepository();
    
    public PessoaService() {
        pessoas = repository.carregar(); // Carrega os dados do arquivo JSON ao iniciar o serviço
    }

   public boolean cadastrar(Pessoa pessoa) {

    if (!validarPessoa(pessoa)) {
        return false;
    }

    if (!CpfValidator.validar(pessoa.getCpf())) {
        return false;
    }

    // Remove pontos e traços do CPF antes de armazená-lo
    pessoa.setCpf(CpfValidator.normalizar(pessoa.getCpf()));

    if (buscarPorCpf(pessoa.getCpf()) != null) {
        return false;
    }

    pessoas.add(pessoa);
    repository.salvar(pessoas);

    return true;
}

    public void listar() {

        if (pessoas.isEmpty()) {
            System.out.println("Nenhuma pessoa cadastrada.");
            return;

        }

        for (Pessoa p : pessoas) {

            System.out.println("Nome: " + p.getNome());
            System.out.println("CPF: " + p.getCpf());
            System.out.println("Idade: " + p.getIdade());
            System.out.println("Email: " + p.getEmail());
            System.out.println("Telefone: " + p.getTelefone());
            System.out.println("---------------------------");
        }
    }

    public Pessoa buscarPorCpf(String cpf) {
        for (Pessoa p : pessoas) {
        if (CpfValidator.normalizar(p.getCpf())
            .equals(CpfValidator.normalizar(cpf))) {
                return p;
            }
        }
        return null; // Retorna null se a pessoa não for encontrada
    }

   public boolean removerPorCpf(String cpf) {
    Pessoa pessoa = buscarPorCpf(cpf);

    if (pessoa != null) {
        pessoas.remove(pessoa);
        repository.salvar(pessoas);

        return true;
    }

    return false;
}
    public boolean atualizarPorCpf(String cpf, Pessoa pessoaAtualizada) {

        Pessoa pessoaExistente = buscarPorCpf(cpf);

        if (pessoaExistente != null) {

            if (!validarPessoa(pessoaAtualizada)) {
                return false; // Retorna false se a validação falhar
            }

            if (!CpfValidator.validar(pessoaAtualizada.getCpf())) {
                return false;
            }
            pessoaAtualizada.setCpf(
                CpfValidator.normalizar(pessoaAtualizada.getCpf())
            );

            Pessoa cpfExistente = buscarPorCpf(pessoaAtualizada.getCpf());

            if (cpfExistente != null && cpfExistente != pessoaExistente) {
                return false;
            }
pessoaExistente.setNome(pessoaAtualizada.getNome());
pessoaExistente.setCpf(pessoaAtualizada.getCpf());
pessoaExistente.setIdade(pessoaAtualizada.getIdade());
pessoaExistente.setEmail(pessoaAtualizada.getEmail());
pessoaExistente.setTelefone(pessoaAtualizada.getTelefone());

repository.salvar(pessoas);

return true;
        }
        return false;
    }

    private boolean validarPessoa(Pessoa pessoa) {
        if (pessoa.getNome() == null || pessoa.getNome().isBlank()) {
            return false;

        }
        if (pessoa.getCpf() == null || pessoa.getCpf().isBlank()) {
            return false;
        }
        if (pessoa.getIdade() <= 0 || pessoa.getIdade() > 120) {
            return false;
        }
        return true;
    }
}
