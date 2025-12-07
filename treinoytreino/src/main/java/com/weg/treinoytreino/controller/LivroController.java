package com.weg.treinoytreino.controller;

import com.weg.treinoytreino.dto.livro.LivroRequestDTO;
import com.weg.treinoytreino.dto.livro.LivroResponseDTO;
import com.weg.treinoytreino.service.LivroService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/livro")
@AllArgsConstructor
public class LivroController {

    private LivroService livroService;

    @PostMapping
    public ResponseEntity<LivroResponseDTO> cadastrarLivro(
            @RequestBody LivroRequestDTO requestDTO
    ){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(livroService.cadastrarLivro(requestDTO));
    }

    @GetMapping
    public ResponseEntity<List<LivroResponseDTO>> listarTodosLivros(){
        return ResponseEntity.status(HttpStatus.OK)
                .body(livroService.listarTodosLivros());
    }

    @GetMapping("/{idLivro}")
    public ResponseEntity<LivroResponseDTO> buscarPorIdLivro(
            @PathVariable Long idLivro
    ){
        return ResponseEntity.status(HttpStatus.OK)
                .body(livroService.buscarPorIdLivro(idLivro));
    }

    @PutMapping("/{idLivro}")
    public ResponseEntity<LivroResponseDTO> atualizarLivro(
            @PathVariable Long idLivro,
            @RequestBody LivroRequestDTO requestDTO
    ){
        return ResponseEntity.status(HttpStatus.OK)
                .body(livroService.atualizarLivro(idLivro,requestDTO));
    }

    @DeleteMapping("/{idLivro}")
    public ResponseEntity<Void> deletarLivro(
            @PathVariable Long idLivro
    ){
        livroService.deletarLivro(idLivro);
        return ResponseEntity.status(HttpStatus.NO_CONTENT)
                .build();
    }
}
