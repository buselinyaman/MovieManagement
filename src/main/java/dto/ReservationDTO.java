package dto;

import java.time.LocalDate;

public class ReservationDTO {

    private Long id;
    private LocalDate reservationDate;
    private String seatNumber;
    private String status;

    private Long movieId;
    private String movieTitle;

    private Long customerId;
    private String customerName;

    public ReservationDTO() {
    }

    public ReservationDTO(Long id, LocalDate reservationDate, String seatNumber, String status,
                          Long movieId, String movieTitle, Long customerId, String customerName) {
        this.id = id;
        this.reservationDate = reservationDate;
        this.seatNumber = seatNumber;
        this.status = status;
        this.movieId = movieId;
        this.movieTitle = movieTitle;
        this.customerId = customerId;
        this.customerName = customerName;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDate getReservationDate() { return reservationDate; }
    public void setReservationDate(LocalDate reservationDate) { this.reservationDate = reservationDate; }

    public String getSeatNumber() { return seatNumber; }
    public void setSeatNumber(String seatNumber) { this.seatNumber = seatNumber; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Long getMovieId() { return movieId; }
    public void setMovieId(Long movieId) { this.movieId = movieId; }

    public String getMovieTitle() { return movieTitle; }
    public void setMovieTitle(String movieTitle) { this.movieTitle = movieTitle; }

    public Long getCustomerId() { return customerId; }
    public void setCustomerId(Long customerId) { this.customerId = customerId; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }
}