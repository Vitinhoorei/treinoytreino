package com.weg.treinoytreino.mapper;


import com.weg.treinoytreino.dto.livro.LivroRequestDTO;
import com.weg.treinoytreino.dto.livro.LivroResponseDTO;
import com.weg.treinoytreino.model.Autor;
import com.weg.treinoytreino.model.Livro;
import org.springframework.stereotype.Component;

@Component
public class LivroMapper {

    public Livro paraEntidade(LivroRequestDTO requestDTO) {
        return new Livro(
                requestDTO.titulo(),
                requestDTO.genero(),
                requestDTO.anoPublicacao()
        );
    }

    public LivroResponseDTO paraResposta(Livro livro) {
        return new LivroResponseDTO(
                livro.getId(),
                livro.getTitulo(),
                livro.getGenero(),
                livro.getAnoPublicacao(),
                livro.getAutor().getId()
        );
    }

    public Livro paraUpdate(Livro livro, LivroRequestDTO requestDTO) {
        if (requestDTO.titulo() != livro.getTitulo() && requestDTO.titulo() != null) {
            livro.setTitulo(requestDTO.titulo());
        }
        if (requestDTO.genero() != livro.getGenero() && requestDTO.genero() != null) {
            livro.setGenero(requestDTO.genero());
        }

        return livro;
    }
}
