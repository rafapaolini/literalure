package com.literalura;

import com.literalura.menu.Menu;
import com.literalura.service.AutorService;
import com.literalura.service.LivroService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LiteraluraApplication implements CommandLineRunner {

    private final LivroService livroService;
    private final AutorService autorService;

    public LiteraluraApplication(LivroService livroService, AutorService autorService) {
        this.livroService = livroService;
        this.autorService = autorService;
    }

    public static void main(String[] args) {
        SpringApplication.run(LiteraluraApplication.class, args);
    }

    @Override
    public void run(String... args) {
        Menu menu = new Menu(livroService, autorService);
        menu.iniciar();
    }
}










