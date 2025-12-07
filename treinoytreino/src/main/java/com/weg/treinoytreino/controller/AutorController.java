package com.weg.treinoytreino.controller;

import com.weg.treinoytreino.dto.autor.AutorRequestDTO;
import com.weg.treinoytreino.dto.autor.AutorResponseDTO;
import com.weg.treinoytreino.service.AutorService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/autor")
@AllArgsConstructor
public class AutorController {

    private AutorService autorService;

    @PostMapping
    public ResponseEntity<AutorResponseDTO> cadastrarAutor(
            @RequestBody AutorRequestDTO requestDTO
    ){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(autorService.cadastrarAutor(requestDTO));
    }

    @GetMapping
    public ResponseEntity<List<AutorResponseDTO>> listarTodosAutores(){
        return ResponseEntity.status(HttpStatus.OK)
                .body(autorService.listarTodosAutores());
    }

    @GetMapping("/{idAutor}")
    public ResponseEntity<AutorResponseDTO> buscarPorIdAutor(
            @PathVariable Long idAutor
    ){
        return ResponseEntity.status(HttpStatus.OK)
                .body(autorService.buscarPorIdAutor(idAutor));
    }

    @PutMapping("/{idAutor}")
    public ResponseEntity<AutorResponseDTO> atualizarAutor(
            @PathVariable Long idAutor,
            @RequestBody AutorRequestDTO requestDTO
    ){
        return ResponseEntity.status(HttpStatus.OK)
                .body(autorService.atualizarAutor(idAutor,requestDTO));
    }

    @DeleteMapping("/{idAutor}")
    public ResponseEntity<Void> deletarAutor(
            @PathVariable Long idAutor
    ){
        autorService.deletarAutor(idAutor);
        return ResponseEntity.status(HttpStatus.NO_CONTENT)
                .build();
    }
}

