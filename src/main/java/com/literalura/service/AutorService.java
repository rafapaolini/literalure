package com.literalura.service;

import com.literalura.model.Autor;
import com.literalura.repository.AutorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AutorService {

    private final AutorRepository autorRepository;

    public AutorService(AutorRepository autorRepository) {
        this.autorRepository = autorRepository;
    }

    public List<Autor> listarTodos() {
        return autorRepository.findAll();
    }

    public List<Autor> listarVivosEmAno(int ano) {
        return autorRepository.findByAnoNascimentoLessThanEqualAndAnoFalecimentoGreaterThanEqual(ano, ano);
    }

    public Autor salvar(Autor autor) {
        List<Autor> existentes = autorRepository.findByNome(autor.getNome());
        if (!existentes.isEmpty()) {
            return existentes.get(0); // evita duplicata
        }
        return autorRepository.save(autor);
    }
}












