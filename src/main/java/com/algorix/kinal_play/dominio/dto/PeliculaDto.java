package com.algorix.kinal_play.dominio.dto;

import com.algorix.kinal_play.dominio.Genre;

import java.time.LocalDate;

public record PeliculaDto(
        String name,
        String daration,
        Genre genre,
        LocalDate releaseDate,
        Double rating
) {
}
