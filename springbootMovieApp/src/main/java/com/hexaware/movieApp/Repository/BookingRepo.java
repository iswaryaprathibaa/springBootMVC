package com.hexaware.movieApp.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hexaware.movieApp.Entity.Booking;

public interface BookingRepo extends JpaRepository<Booking,Integer> {

}
