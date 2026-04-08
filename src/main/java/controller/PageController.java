package controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import service.MovieService;
import service.CustomerService;
import service.ReservationService;

@Controller
public class PageController {

    private final MovieService movieService;
    private final CustomerService customerService;
    private final ReservationService reservationService;

    public PageController(MovieService movieService,
                          CustomerService customerService,
                          ReservationService reservationService) {
        this.movieService = movieService;
        this.customerService = customerService;
        this.reservationService = reservationService;
    }

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @GetMapping("/ui/movies")
    public String movies(Model model) {
        model.addAttribute("movies", movieService.getAllMovies());
        return "movies";
    }

    @GetMapping("/ui/customers")
    public String customers(Model model) {
        model.addAttribute("customers", customerService.getAllCustomers());
        return "customers";
    }

    @GetMapping("/ui/reservations")
    public String reservations(Model model) {
        model.addAttribute("reservations", reservationService.getAllReservations());
        return "reservations";
    }
}