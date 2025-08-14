package com.literalura.service;

import com.literalura.model.Autor;
import com.literalura.model.Livro;
import com.literalura.repository.LivroRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LivroService {

    private final LivroRepository livroRepository;
    private final AutorService autorService;
    private final GutendexClient gutendexClient;

    public LivroService(LivroRepository livroRepository, AutorService autorService, GutendexClient gutendexClient) {
        this.livroRepository = livroRepository;
        this.autorService = autorService;
        this.gutendexClient = gutendexClient;
    }

    public List<Livro> listarTodos() {
        return livroRepository.findAll();
    }

    public List<Livro> buscarPorTitulo(String titulo) {
        List<Livro> livrosDb = livroRepository.findByTituloContainingIgnoreCase(titulo);
        if (!livrosDb.isEmpty()) {
            return livrosDb;
        }

        List<Livro> livrosApi = gutendexClient.buscarLivroNaApi(titulo);

        for (Livro livro : livrosApi) {
            // Salvar autor primeiro e garantir que não seja nulo
            Autor autor = livro.getAutor();
            if (autor != null) {
                Autor autorSalvo = autorService.salvar(autor);
                livro.setAutor(autorSalvo);
            }

            // Verificar duplicata: título + idioma + autor não nulo
            boolean exists = livroRepository.findByTituloContainingIgnoreCase(livro.getTitulo())
                    .stream()
                    .anyMatch(l ->
                            l.getIdioma().equals(livro.getIdioma()) &&
                                    l.getAutor() != null &&
                                    livro.getAutor() != null &&
                                    l.getAutor().getNome().equals(livro.getAutor().getNome())
                    );

            if (!exists) {
                livroRepository.save(livro);
            }
        }

        // Retorna apenas os livros que têm autor definido
        livrosApi.removeIf(l -> l.getAutor() == null);
        return livrosApi;
    }

    public List<Livro> buscarPorIdioma(String idioma) {
        return livroRepository.findByIdiomaIgnoreCase(idioma);
    }
}











