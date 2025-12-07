package com.weg.treinoytreino.exception.livro;

public class LivroJaExisteException extends RuntimeException {
    public LivroJaExisteException() {
        super("Livro já existe.");
    }
}
