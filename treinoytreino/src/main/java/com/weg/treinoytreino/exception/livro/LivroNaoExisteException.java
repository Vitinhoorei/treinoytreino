package com.weg.treinoytreino.exception.livro;

public class LivroNaoExisteException extends RuntimeException {
    public LivroNaoExisteException() {
        super("Livro não existe.");
    }
}
