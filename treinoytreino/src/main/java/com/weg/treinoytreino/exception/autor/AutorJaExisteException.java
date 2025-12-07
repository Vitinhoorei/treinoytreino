package com.weg.treinoytreino.exception.autor;

public class AutorJaExisteException extends RuntimeException {
    public AutorJaExisteException() {
        super("Autor já existe.");
    }
}
