package com.literalura.menu;

import com.literalura.model.Livro;
import com.literalura.model.Autor;
import com.literalura.service.LivroService;
import com.literalura.service.AutorService;

import java.util.List;
import java.util.Scanner;

public class Menu {

    private final LivroService livroService;
    private final AutorService autorService;
    private final Scanner scanner = new Scanner(System.in);

    public Menu(LivroService livroService, AutorService autorService) {
        this.livroService = livroService;
        this.autorService = autorService;
    }

    public void iniciar() {
        int opcao;
        do {
            System.out.println("Escolha o número de sua opção:");
            System.out.println("1 - Buscar livro pelo título");
            System.out.println("2 - Listar todos os livros registrados");
            System.out.println("3 - Listar livros por idioma");
            System.out.println("4 - Listar autores registrados");
            System.out.println("5 - Listar autores vivos em determinado ano");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");
            opcao = Integer.parseInt(scanner.nextLine());

            switch (opcao) {
                case 1 -> buscarLivro();
                case 2 -> listarTodosLivros();
                case 3 -> listarLivrosPorIdioma();
                case 4 -> listarAutores();
                case 5 -> listarAutoresVivos();
            }
        } while (opcao != 0);
    }

    private void buscarLivro() {
        System.out.print("Digite o título do livro: ");
        String titulo = scanner.nextLine();
        List<Livro> livros = livroService.buscarPorTitulo(titulo);
        if (livros.isEmpty()) {
            System.out.println("Livro não encontrado.");
        } else {
            livros.forEach(this::exibirLivro);
        }
    }

    private void listarTodosLivros() {
        List<Livro> livros = livroService.listarTodos();
        if (livros.isEmpty()) {
            System.out.println("Nenhum livro registrado.");
        } else {
            livros.forEach(this::exibirLivro);
        }
    }

    private void listarLivrosPorIdioma() {
        System.out.print("Digite o idioma: ");
        String idioma = scanner.nextLine();
        List<Livro> livros = livroService.buscarPorIdioma(idioma);
        if (livros.isEmpty()) {
            System.out.println("Nenhum livro encontrado para esse idioma.");
        } else {
            livros.forEach(this::exibirLivro);
        }
    }

    private void listarAutores() {
        List<Autor> autores = autorService.listarTodos();
        if (autores.isEmpty()) {
            System.out.println("Nenhum autor registrado.");
        } else {
            autores.forEach(a -> System.out.println(a.getNome()));
        }
    }

    private void listarAutoresVivos() {
        System.out.print("Digite o ano: ");
        int ano = Integer.parseInt(scanner.nextLine());
        List<Autor> autores = autorService.listarVivosEmAno(ano);
        if (autores.isEmpty()) {
            System.out.println("Nenhum autor vivo nesse ano.");
        } else {
            autores.forEach(a -> System.out.println(a.getNome()));
        }
    }

    private void exibirLivro(Livro livro) {
        System.out.println("----- LIVRO -----");
        System.out.println("Título: " + livro.getTitulo());
        System.out.println("Autor: " + (livro.getAutor() != null ? livro.getAutor().getNome() : "Desconhecido"));
        System.out.println("Idioma: " + livro.getIdioma());
        System.out.println("Downloads: " + livro.getNumeroDownloads());
        System.out.println();
    }
}










