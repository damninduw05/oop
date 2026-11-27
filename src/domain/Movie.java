package domain;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Movie {
    private int movieId;
    private String title;
    private String description;
    private int durationMinutes;
    private LocalDate releaseDate;
    private String language;
    private String ageRating;
    private MovieStatus movieStatus;
    private LocalDateTime createdAt;

    public Movie(int movieId, String title, String description, int durationMinutes, LocalDate releaseDate, String language, String ageRating, MovieStatus movieStatus, LocalDateTime createdAt) {
        this.movieId = movieId;
        this.title = title;
        this.description = description;
        this.durationMinutes = durationMinutes;
        this.releaseDate = releaseDate;
        this.language = language;
        this.ageRating = ageRating;
        this.movieStatus = movieStatus;
        this.createdAt = createdAt;
    }

    public int getMovieId() { return movieId; }
    public void setMovieId(int movieId) { this.movieId = movieId; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public int getDurationMinutes() { return durationMinutes; }
    public void setDurationMinutes(int durationMinutes) { this.durationMinutes = durationMinutes; }
    public LocalDate getReleaseDate() { return releaseDate; }
    public void setReleaseDate(LocalDate releaseDate) { this.releaseDate = releaseDate; }
    public String getLanguage() { return language; }
    public void setLanguage(String language) { this.language = language; }
    public String getAgeRating() { return ageRating; }
    public void setAgeRating(String ageRating) { this.ageRating = ageRating; }
    public MovieStatus getMovieStatus() { return movieStatus; }
    public void setMovieStatus(MovieStatus movieStatus) { this.movieStatus = movieStatus; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}