package com.sau.mm.service;

import com.sau.mm.dto.MovieDTO;
import com.sau.mm.exception.ErrorMessages;
import com.sau.mm.exception.ResourceAlreadyExistsException;
import com.sau.mm.exception.ResourceNotFoundException;
import com.sau.mm.model.Movie;
import com.sau.mm.repository.MovieRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovieServiceImpl implements MovieService {

    private static final Logger logger = LoggerFactory.getLogger(MovieServiceImpl.class);
    private final MovieRepository movieRepository;

    public MovieServiceImpl(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    @Override
    public MovieDTO getMovieById(Long id) {
        return movieRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(ErrorMessages.ERROR_MOVIE_NOT_FOUND + ": " + id))
                .viewAsMovieDTO();
    }

    @Override
    public List<MovieDTO> getAllMovies() {
        return movieRepository.findAllByOrderByIdAsc()
                .stream()
                .map(Movie::viewAsMovieDTO)
                .toList();
    }

    @Override
    public MovieDTO createMovie(Movie movie) {
        if (movie.getId() != 0 && movieRepository.findById(movie.getId()).isPresent()) {
            throw new ResourceAlreadyExistsException(ErrorMessages.ERROR_MOVIE_ALREADY_EXIST + ": " + movie.getId());
        }

        Movie saved = movieRepository.save(movie);
        logger.info("New movie created by user: {} | movieId={} | title={}",
                getCurrentUsername(), saved.getId(), saved.getTitle());

        return saved.viewAsMovieDTO();
    }

    @Override
    public MovieDTO updateMovie(Long id, Movie movie) {
        movieRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(ErrorMessages.ERROR_MOVIE_NOT_FOUND + ": " + id));
        movie.setId(id);
        return movieRepository.save(movie).viewAsMovieDTO();
    }

    @Override
    public void deleteMovie(Long id) {
        movieRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(ErrorMessages.ERROR_MOVIE_NOT_FOUND + ": " + id));
        movieRepository.deleteById(id);
    }

    private String getCurrentUsername() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        return authentication != null ? authentication.getName() : "anonymous";
    }
}