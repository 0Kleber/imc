package com.example.imc.utils;

import com.example.imc.model.Pessoa;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ArquivoUtil {
    private static final String FILE_NAME = "dados_pessoas.txt";

    public static void salvarPessoas(List<Pessoa> pessoas) throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Pessoa p : pessoas) {
                writer.println(p.getNome() + "," + p.getAltura() + "," + p.getPeso());
            }
        }
    }

    public static List<Pessoa> carregarPessoas() throws IOException {
        List<Pessoa> lista = new ArrayList<>();
        File file = new File(FILE_NAME);
        if (!file.exists()) return lista;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String linha;
            while ((linha = reader.readLine()) != null) {
                String[] dados = linha.split(",");
                if (dados.length == 3) {
                    lista.add(new Pessoa(dados[0], Double.parseDouble(dados[1]), Double.parseDouble(dados[2])));
                }
            }
        }
        return lista;
    }
}
