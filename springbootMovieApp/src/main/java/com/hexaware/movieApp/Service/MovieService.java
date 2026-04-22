package com.hexaware.movieApp.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hexaware.movieApp.Entity.Movie;
import com.hexaware.movieApp.Repository.MovieRepo;

@Service
public class MovieService {
	@Autowired
	MovieRepo repo;

	public Movie saveMovie(Movie m) {
		Movie res=repo.save(m);
		return res;
	}

	public List<Movie> saveMovies(List<Movie> m) {
		List<Movie> list=repo.saveAll(m);
		return list;
	}

	public List<Movie> showAllMovies() {
		List<Movie> res=repo.findAll();
		return res;
	}

	public Movie findMovie(int id) {
		Movie m=repo.findById(id).orElse(null);
		if(m!=null) {
		return m;}
		else {
			return null;
		}
	}

	public String deleteM(int id) {
		Movie m=repo.findById(id).orElse(null);
		if(m!=null) {
		repo.delete(m);
		return "Movie deleted";
		}
		else {
			return "No Movie found";
		}
		
	}

	public String updateMovie(int id, Movie updatedm) {
		Movie m=repo.findById(id).orElse(null);
		if(m!=null) {
		
		m.setName(updatedm.getName());
		m.setLanguage(updatedm.getLanguage());
		m.setGenre(updatedm.getGenre());
		m.setDuration(updatedm.getDuration());
		m.setTicketPrice(updatedm.getTicketPrice());
		repo.save(m);
		
		return "Movie updated";
		}
		else {
			return "No Movie found";
		}
	
	}

}
