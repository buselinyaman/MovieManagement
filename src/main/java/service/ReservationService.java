package service;

import dto.ReservationDTO;
import model.Customer;
import model.Movie;
import model.Reservation;
import exception.ResourceNotFoundException;
import repository.CustomerRepository;
import repository.MovieRepository;
import repository.ReservationRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReservationService {

    private static final Logger log = LoggerFactory.getLogger(ReservationService.class);

    private final ReservationRepository reservationRepository;
    private final MovieRepository movieRepository;
    private final CustomerRepository customerRepository;

    public ReservationService(ReservationRepository reservationRepository,
                              MovieRepository movieRepository,
                              CustomerRepository customerRepository) {
        this.reservationRepository = reservationRepository;
        this.movieRepository = movieRepository;
        this.customerRepository = customerRepository;
    }

    public List<ReservationDTO> getAllReservations() {
        return reservationRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public ReservationDTO getReservationById(Long id) {
        Reservation reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reservation not found with id: " + id));
        return toDTO(reservation);
    }

    public ReservationDTO addReservation(ReservationDTO dto) {
        Movie movie = movieRepository.findById(dto.getMovieId())
                .orElseThrow(() -> new ResourceNotFoundException("Movie not found with id: " + dto.getMovieId()));

        Customer customer = customerRepository.findById(dto.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id: " + dto.getCustomerId()));

        Reservation reservation = new Reservation();
        reservation.setReservationDate(dto.getReservationDate());
        reservation.setSeatNumber(dto.getSeatNumber());
        reservation.setStatus(dto.getStatus());
        reservation.setMovie(movie);
        reservation.setCustomer(customer);

        Reservation saved = reservationRepository.save(reservation);
        log.info("New reservation added with id: {}", saved.getId());
        return toDTO(saved);
    }

    public ReservationDTO updateReservation(Long id, ReservationDTO dto) {
        Reservation reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reservation not found with id: " + id));

        Movie movie = movieRepository.findById(dto.getMovieId())
                .orElseThrow(() -> new ResourceNotFoundException("Movie not found with id: " + dto.getMovieId()));

        Customer customer = customerRepository.findById(dto.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id: " + dto.getCustomerId()));

        reservation.setReservationDate(dto.getReservationDate());
        reservation.setSeatNumber(dto.getSeatNumber());
        reservation.setStatus(dto.getStatus());
        reservation.setMovie(movie);
        reservation.setCustomer(customer);

        Reservation updated = reservationRepository.save(reservation);
        log.info("Reservation updated with id: {}", updated.getId());
        return toDTO(updated);
    }

    public String deleteReservation(Long id) {
        Reservation reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reservation not found with id: " + id));
        reservationRepository.delete(reservation);
        log.info("Reservation deleted with id: {}", id);
        return "Reservation deleted successfully.";
    }

    private ReservationDTO toDTO(Reservation reservation) {
        return new ReservationDTO(
                reservation.getId(),
                reservation.getReservationDate(),
                reservation.getSeatNumber(),
                reservation.getStatus(),
                reservation.getMovie().getId(),
                reservation.getMovie().getTitle(),
                reservation.getCustomer().getId(),
                reservation.getCustomer().getName()
        );
    }
}