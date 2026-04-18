package com.sau.mm.controller;

import com.sau.mm.dto.ClassificationDTO;
import com.sau.mm.model.Category;
import com.sau.mm.model.Classification;
import com.sau.mm.model.Movie;
import com.sau.mm.repository.CategoryRepository;
import com.sau.mm.repository.MovieRepository;
import com.sau.mm.service.CategoryService;
import com.sau.mm.service.ClassificationService;
import com.sau.mm.service.MovieService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/classifications")
public class ClassificationPageController {

    private final ClassificationService classificationService;
    private final MovieService movieService;
    private final CategoryService categoryService;
    private final MovieRepository movieRepository;
    private final CategoryRepository categoryRepository;

    public ClassificationPageController(ClassificationService classificationService,
                                        MovieService movieService,
                                        CategoryService categoryService,
                                        MovieRepository movieRepository,
                                        CategoryRepository categoryRepository) {
        this.classificationService = classificationService;
        this.movieService = movieService;
        this.categoryService = categoryService;
        this.movieRepository = movieRepository;
        this.categoryRepository = categoryRepository;
    }

    @GetMapping
    public String listClassifications(Model model) {
        model.addAttribute("classifications", classificationService.getAllClassifications());
        return "classification-list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("classification", new ClassificationDTO());
        model.addAttribute("movies", movieService.getAllMovies());
        model.addAttribute("categories", categoryService.getAllCategories());
        return "classification-form";
    }

    @PostMapping("/add")
    public String addClassification(@ModelAttribute ClassificationDTO classificationDTO) {
        Movie movie = movieRepository.findById(classificationDTO.getMovieId()).orElseThrow();
        Category category = categoryRepository.findById(classificationDTO.getCategoryId()).orElseThrow();

        Classification classification = new Classification();
        classification.setMovie(movie);
        classification.setCategory(category);

        classificationService.createClassification(classification);
        return "redirect:/classifications";
    }

    @GetMapping("/delete/{id}")
    public String deleteClassification(@PathVariable Long id) {
        classificationService.deleteClassification(id);
        return "redirect:/classifications";
    }
}