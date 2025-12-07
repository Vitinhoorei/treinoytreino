package com.weg.treinoytreino.service;

import com.weg.treinoytreino.dto.autor.AutorRequestDTO;
import com.weg.treinoytreino.dto.autor.AutorResponseDTO;
import com.weg.treinoytreino.exception.autor.AutorJaExisteException;
import com.weg.treinoytreino.exception.autor.AutorNaoExisteException;
import com.weg.treinoytreino.mapper.AutorMapper;
import com.weg.treinoytreino.model.Autor;
import com.weg.treinoytreino.repository.AutorRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class AutorService {
    private AutorMapper autorMapper;
    private AutorRepository autorRepository;


    public AutorResponseDTO cadastrarAutor(AutorRequestDTO requestDTO) {
        if (autorRepository.existsByNome(requestDTO.nome())){
            throw new AutorJaExisteException();
        }

        return autorMapper.paraResposta(autorRepository.save(autorMapper.paraEntidade(requestDTO)));
    }

    public List<AutorResponseDTO> listarTodosAutores() {
        return autorRepository.findAll()
                .stream()
                .map(autorMapper::paraResposta)
                .toList();
    }

    public AutorResponseDTO buscarPorIdAutor(Long idAutor) {
        return autorMapper.paraResposta(autorRepository.findById(idAutor)
                .orElseThrow(() -> new AutorNaoExisteException()));
    }

    public AutorResponseDTO atualizarAutor(Long idAutor, AutorRequestDTO requestDTO) {
        Autor autor = autorRepository.findById(idAutor)
                .orElseThrow(() -> new AutorNaoExisteException());

        autor = autorMapper.paraUpdate(autor,requestDTO);
        return autorMapper.paraResposta(autorRepository.save(autor));
    }

    public void deletarAutor(Long idAutor) {
        if (!autorRepository.existsById(idAutor)){
            throw new AutorNaoExisteException();
        }
        autorRepository.deleteById(idAutor);
    }
}
