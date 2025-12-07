package com.weg.treinoytreino.service;

import com.weg.treinoytreino.dto.livro.LivroRequestDTO;
import com.weg.treinoytreino.dto.livro.LivroResponseDTO;
import com.weg.treinoytreino.exception.autor.AutorNaoExisteException;
import com.weg.treinoytreino.exception.livro.LivroJaExisteException;
import com.weg.treinoytreino.exception.livro.LivroNaoExisteException;
import com.weg.treinoytreino.mapper.LivroMapper;
import com.weg.treinoytreino.model.Livro;
import com.weg.treinoytreino.repository.LivroRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class LivroService {
    private final LivroMapper livroMapper;
    private final LivroRepository livroRepository;

    public LivroResponseDTO cadastrarLivro(LivroRequestDTO requestDTO) {
        if (livroRepository.existsByTitulo(requestDTO.titulo())){
            throw new LivroJaExisteException();
        }
        return livroMapper.paraResposta(livroRepository.save(livroMapper.paraEntidade(requestDTO)));
    }

    public List<LivroResponseDTO> listarTodosLivros() {
        return livroRepository.findAll()
                .stream()
                .map(livroMapper::paraResposta)
                .toList();
    }

    public LivroResponseDTO buscarPorIdLivro(Long idLivro) {
        return livroMapper.paraResposta(livroRepository.findById(idLivro)
                .orElseThrow(() -> new LivroNaoExisteException()));
    }

    public LivroResponseDTO atualizarLivro(Long idLivro, LivroRequestDTO requestDTO) {
        Livro livro = livroRepository.findById(idLivro)
                .orElseThrow(() -> new LivroNaoExisteException());
        livro = livroMapper.paraUpdate(livro,requestDTO);

        return livroMapper.paraResposta(livroRepository.save(livro));
    }

    public void deletarLivro(Long idLivro) {
        if (!livroRepository.existsById(idLivro)){
            throw new AutorNaoExisteException();
        }
        livroRepository.deleteById(idLivro);
    }
}
