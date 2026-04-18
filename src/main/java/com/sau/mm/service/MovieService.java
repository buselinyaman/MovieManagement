package com.sau.mm.service;

import com.sau.mm.dto.MovieDTO;
import com.sau.mm.model.Movie;

import java.util.List;

public interface MovieService {
    List<MovieDTO> getAllMovies();
    MovieDTO getMovieById(Long id);
    MovieDTO createMovie(Movie movie);
    MovieDTO updateMovie(Long id, Movie movie);
    void deleteMovie(Long id);
}