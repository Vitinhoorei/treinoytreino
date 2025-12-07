package com.weg.treinoytreino.exception.autor;

public class AutorNaoExisteException extends RuntimeException {
    public AutorNaoExisteException() {
        super("Autor não existe.");
    }
}
