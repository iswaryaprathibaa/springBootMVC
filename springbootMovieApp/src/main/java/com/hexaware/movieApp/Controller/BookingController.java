package com.hexaware.movieApp.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hexaware.movieApp.Entity.Booking;
import com.hexaware.movieApp.Service.BookingService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/Booking")
public class BookingController {
	@Autowired
	BookingService serv;
	
	@PostMapping("/bookTicket")
	public String bookTicket(@Valid @RequestBody Booking b)
	{
		return serv.reserveTickets(b);
		 
	}
	@PutMapping("/cancelTicket/{id}")
	public String cancelTicket(@PathVariable int id)
	{
		return serv.cancelBooking(id);
	}
	@GetMapping("/search/{id}")
	public Booking searchBooking(@PathVariable int id)
	{
		return serv.searchBooking(id);
	}
	@GetMapping("/showAllBooking")
	public List<Booking> showAll()
	{
		return serv.showAllBookings();
	}
	@GetMapping("/showByMem/{id}")
	public Booking showByMem(@PathVariable int id)
	{
		return serv.searchByMem(id);
	}
}
