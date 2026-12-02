package src;

import java.util.ArrayList;

public class PessoaService {

        private ArrayList<Pessoa> pessoas = new ArrayList<>();

        public void cadastrar(Pessoa pessoa) {
            pessoas.add(pessoa);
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
                if (p.getCpf().equals(cpf)) {
                    return p;
                }
            }
            return null; // Retorna null se a pessoa não for encontrada
        }
        
        public boolean removerPorCpf(String cpf) {
            Pessoa pessoa = buscarPorCpf(cpf);
            if (pessoa != null) {
                pessoas.remove(pessoa);
                return true; // Remoção bem-sucedida
            }
            return false; // Pessoa não encontrada
        }
        
        public boolean atualizarPorCpf(String cpf, Pessoa pessoaAtualizada) {
            Pessoa pessoaExistente = buscarPorCpf(cpf);
            if (pessoaExistente != null) {
                pessoaExistente.setNome(pessoaAtualizada.getNome());
                pessoaExistente.setIdade(pessoaAtualizada.getIdade());
                pessoaExistente.setEmail(pessoaAtualizada.getEmail());
                pessoaExistente.setTelefone(pessoaAtualizada.getTelefone());
                return true; // Atualização bem-sucedida
            }
            return false; // Pessoa não encontrada
        }
    }
