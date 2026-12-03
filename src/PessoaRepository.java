package src;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class PessoaRepository {

    private String arquivo = "pessoas.json";

    public void salvar(ArrayList<Pessoa> pessoas) {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();

        String json = gson.toJson(pessoas);

        try {
            FileWriter writer = new FileWriter(arquivo);
            writer.write(json);
            writer.close();
        } catch (IOException e) {
            System.out.println("Erro ao salvar os dados: " + e.getMessage());
        }
    }

    public ArrayList<Pessoa> carregar() {
        Gson gson = new Gson();

        try {
            java.io.FileReader reader = new java.io.FileReader(arquivo);

            java.lang.reflect.Type tipo = new com.google.gson.reflect.TypeToken<ArrayList<Pessoa>>() {
            }.getType();
            ArrayList<Pessoa> pessoas = gson.fromJson(reader, tipo);

            reader.close();

            if (pessoas == null) {
                return new ArrayList<>(); // Retorna uma lista vazia se o arquivo estiver vazio
            }
            return pessoas;
        } catch (Exception e) {
            System.out.println("Erro ao carregar os dados: " + e.getMessage());
            return new ArrayList<>(); // Retorna uma lista vazia em caso de erro
        }
    }
}