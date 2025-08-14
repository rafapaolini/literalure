package com.literalura.service;

import com.literalura.model.Autor;
import com.literalura.model.Livro;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

@Service
public class GutendexClient {

    private final ObjectMapper objectMapper = new ObjectMapper();

    public List<Livro> buscarLivroNaApi(String titulo) {
        String url = "https://gutendex.com/books/?search=" + titulo.replace(" ", "%20");
        List<Livro> livros = new ArrayList<>();
        try {
            JsonNode root = objectMapper.readTree(new URL(url));
            JsonNode results = root.path("results");

            for (JsonNode node : results) {
                String bookTitle = node.path("title").asText();
                int downloads = node.path("download_count").asInt();
                String language = node.path("languages").get(0).asText();

                JsonNode authorsNode = node.path("authors");
                String authorName = "Desconhecido";
                Integer birth = null;
                Integer death = null;

                if (authorsNode.isArray() && authorsNode.size() > 0) {
                    JsonNode author = authorsNode.get(0);
                    authorName = author.path("name").asText();
                    birth = author.hasNonNull("birth_year") ? author.path("birth_year").asInt() : null;
                    death = author.hasNonNull("death_year") ? author.path("death_year").asInt() : null;
                }

                Autor autor = new Autor(authorName, birth, death);
                Livro livro = new Livro(bookTitle, language, downloads, autor);
                livros.add(livro);
            }

        } catch (IOException e) {
            System.out.println("Erro ao buscar livro na API: " + e.getMessage());
        }

        return livros;
    }
}














