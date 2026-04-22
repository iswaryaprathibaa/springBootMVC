package com.hexaware.movieApp.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hexaware.movieApp.Entity.Movie;
import com.hexaware.movieApp.Service.MovieService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/Movie")
public class MovieController {
	@Autowired
	MovieService serv;
	
	@PostMapping("/add")
	public Movie addMovie(@Valid @RequestBody Movie m)
	{
		Movie r=serv.saveMovie(m);
		return r;
	}
	@PostMapping("/addMovies")
	public List<Movie> addMovies(@RequestBody List<@Valid Movie> m)
	{
		List<Movie> r=serv.saveMovies(m);
		return r;
	}
	@GetMapping("/showAll")
	public List<Movie> showAll()
	{
		List<Movie> l=serv.showAllMovies();
		return l;
	}
	@GetMapping("/search/{id}")
	public Movie searchMovie(@PathVariable int id)
	{
		Movie m=serv.findMovie(id);
		return m;
	}
	@DeleteMapping("/delete/{id}")
	public String deleteMovie(@PathVariable int id)
	{
		return serv.deleteM(id);
	}
	@PutMapping("/update/{id}")
	public String updateMovie(@PathVariable int id,@Valid @RequestBody Movie updatedm)
	{
		return serv.updateMovie(id,updatedm);
	}
}
