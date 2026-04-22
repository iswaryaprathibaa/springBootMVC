package com.hexaware.movieApp.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hexaware.movieApp.Entity.Movie;

public interface MovieRepo extends JpaRepository<Movie,Integer>{

}
