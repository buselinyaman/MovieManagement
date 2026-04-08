package dtos;

public class MovieActorDTO {
    private Integer id;
    private Integer movieId;
    private Integer actorId;

    public MovieActorDTO() {}

    public MovieActorDTO(Integer id, Integer movieId, Integer actorId) {
        this.id = id;
        this.movieId = movieId;
        this.actorId = actorId;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Integer getMovieId() { return movieId; }
    public void setMovieId(Integer movieId) { this.movieId = movieId; }

    public Integer getActorId() { return actorId; }
    public void setActorId(Integer actorId) { this.actorId = actorId; }
}
