package com.algorix.kinal_play.dominio.repository;

import com.algorix.kinal_play.dominio.dto.PeliculaDto;
import com.algorix.kinal_play.persistence.entity.PeliculaEntity;

import java.util.List;

public interface PeliculaRepository {
    //Firmas de mantenimiento de DTO
    List<PeliculaDto> obtenerTodo();

}
