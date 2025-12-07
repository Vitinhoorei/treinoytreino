package com.weg.treinoytreino.mapper;

import com.weg.treinoytreino.dto.autor.AutorRequestDTO;
import com.weg.treinoytreino.dto.autor.AutorResponseDTO;
import com.weg.treinoytreino.model.Autor;
import org.springframework.stereotype.Component;

@Component
public class AutorMapper {

    public Autor paraEntidade(AutorRequestDTO requestDTO) {
        return new Autor(
                requestDTO.nome(),
                requestDTO.nacionalidade()
        );
    }

    public AutorResponseDTO paraResposta(Autor autor) {
        return new AutorResponseDTO(
                autor.getId(),
                autor.getNome(),
                autor.getNacionalidade()
        );
    }

    public Autor paraUpdate(Autor autor, AutorRequestDTO requestDTO) {
        if (requestDTO.nome() != autor.getNome() && requestDTO.nome() != null) {
            autor.setNome(requestDTO.nome());
        }
        if (requestDTO.nacionalidade() != autor.getNacionalidade() && requestDTO.nacionalidade() != null) {
            autor.setNacionalidade(requestDTO.nacionalidade());
        }

        return autor;
    }
}
