package com.hexaware.movieApp.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hexaware.movieApp.Entity.Booking;
import com.hexaware.movieApp.Entity.Member;
import com.hexaware.movieApp.Entity.Movie;
import com.hexaware.movieApp.Repository.BookingRepo;
import com.hexaware.movieApp.Repository.MemberRepo;
import com.hexaware.movieApp.Repository.MovieRepo;

@Service
public class BookingService {
	@Autowired
	BookingRepo repo;
	
	@Autowired
	MemberRepo memrepo;
	
	@Autowired
	MovieRepo movierepo;

	public String reserveTickets(Booking b) {
		Member m=memrepo.findById(b.getMemberId()).orElse(null);
		Movie mov=movierepo.findById(b.getMovieId()).orElse(null);
		
		if(m==null)
			return "Member not found";
		else if(mov==null)
			return "No movie found";
		else {
			double total=b.getNoOfSeats()*mov.getTicketPrice();
			b.setTotalAmt(total);
			b.setBookingStatus("Booked");
			repo.save(b);
			return "Ticket booked successfully";
		}
		
	}

	public String cancelBooking(int id) {
		Booking b=repo.findById(id).orElse(null);
		if(b!=null)
		{
			b.setBookingStatus("available");
			repo.save(b);
			return "Booking cancelled";
		}
		return "No such Booking found";
	}

	public Booking searchBooking(int id) {
		Booking b=repo.findById(id).orElse(null);
		if(b!=null)
		{
			return b;
		}
		return null;
	}

	public List<Booking> showAllBookings() {
		List<Booking> list=repo.findAll();
		if(list!=null)return list;
		return null;
	}

	public Booking searchByMem(int id) {
	    Member m = memrepo.findById(id).orElse(null);

	    if (m == null) {
	        return null;
	    } else {
	        List<Booking> list = repo.findAll();

	        for (Booking b : list) {
	            if (b.getMemberId() == id) {
	                return b;
	            }
	        }
	        return null;
	    }
	}
	
	
}
