package com.weg.treinoytreino.dto.livro;

public record LivroResponseDTO(
        Long id,
        String titulo,
        String genero,
        Integer anoPublicacao,
        Long idAutor
) {
}
