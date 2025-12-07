package com.weg.treinoytreino.dto.livro;

public record LivroRequestDTO (
        String titulo,
        String genero,
        Integer anoPublicacao,
        Long idAutor
){
}
