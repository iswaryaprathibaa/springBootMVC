package com.hexaware.movieApp.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

@Entity
public class Movie {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int movieId;
	@NotBlank(message="Name should not be blank")
	private String name;
	@NotBlank(message="language should not be blank")
	private String language;
	@NotBlank(message="genre should not be blank")
	private String genre;
	@Positive(message = "Duration must be greater than 0")
	@DecimalMax(value = "4.0", message = "Duration max is 4 hours")
	private double duration;
	@Positive(message = "Ticket price must be greater than 0")
	@DecimalMax(value = "200.0", message = "Ticket price max is 200")
	private double ticketPrice;
	public int getMovieId() {
		return movieId;
	}
	public void setMovieId(int movieId) {
		this.movieId = movieId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getLanguage() {
		return language;
	}
	public void setLanguage(String language) {
		this.language = language;
	}
	public String getGenre() {
		return genre;
	}
	public void setGenre(String genre) {
		this.genre = genre;
	}
	public double getDuration() {
		return duration;
	}
	public void setDuration(double duration) {
		this.duration = duration;
	}
	public double getTicketPrice() {
		return ticketPrice;
	}
	public void setTicketPrice(double ticketPrice) {
		this.ticketPrice = ticketPrice;
	}
	public Movie(String name, String language, String genre, double duration, double ticketPrice) {
		super();
		this.name = name;
		this.language = language;
		this.genre = genre;
		this.duration = duration;
		this.ticketPrice = ticketPrice;
	}
	public Movie() {
		super();
	}
	@Override
	public String toString() {
		return "Movie [movieId=" + movieId + ", name=" + name + ", language=" + language + ", genre=" + genre
				+ ", duration=" + duration + ", ticketPrice=" + ticketPrice + "]";
	}
	
}
