package controller;

import dto.MovieDTO;
import service.MovieService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/movie")
@CrossOrigin
public class MovieController {

    private final MovieService movieService;

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    @GetMapping("/all")
    public List<MovieDTO> getAllMovies() {
        return movieService.getAllMovies();
    }

    @GetMapping("/get/{id}")
    public MovieDTO getMovieById(@PathVariable Long id) {
        return movieService.getMovieById(id);
    }

    @PostMapping("/add")
    public MovieDTO addMovie(@RequestBody MovieDTO dto) {
        return movieService.addMovie(dto);
    }

    @PutMapping("/update/{id}")
    public MovieDTO updateMovie(@PathVariable Long id, @RequestBody MovieDTO dto) {
        return movieService.updateMovie(id, dto);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteMovie(@PathVariable Long id) {
        return movieService.deleteMovie(id);
    }
}