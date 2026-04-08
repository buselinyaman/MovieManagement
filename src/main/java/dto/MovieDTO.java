package dto;

public class MovieDTO {

    private Long id;
    private String title;
    private String genre;
    private String director;
    private Integer duration;
    private Integer year;

    public MovieDTO() {
    }

    public MovieDTO(Long id, String title, String genre, String director, Integer duration, Integer year) {
        this.id = id;
        this.title = title;
        this.genre = genre;
        this.director = director;
        this.duration = duration;
        this.year = year;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }

    public String getDirector() { return director; }
    public void setDirector(String director) { this.director = director; }

    public Integer getDuration() { return duration; }
    public void setDuration(Integer duration) { this.duration = duration; }

    public Integer getYear() { return year; }
    public void setYear(Integer year) { this.year = year; }
}
