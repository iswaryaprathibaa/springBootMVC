package com.hexaware.movieApp.Entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

@Entity
public class Booking {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int bookingId;
	@NotNull(message = "Booking date should not be null")
//	@JsonFormat(pattern="yyyy-MM-dd")
	private LocalDate bookingDate;
	@Min(value = 1, message = "Minimum 1 seat should be booked")
	private int noOfSeats;
	
	private double totalAmt;
	
	private String bookingStatus;
	@Positive(message = "Member ID must be greater than 0")
	
	private int memberId;
	@Positive(message = "Movie ID must be greater than 0")
	
	private int movieId;
	public int getBookingId() {
		return bookingId;
	}
	public void setBookingId(int bookingId) {
		this.bookingId = bookingId;
	}
	public LocalDate getBookingDate() {
		return bookingDate;
	}
	public void setBookingDate(LocalDate bookingDate) {
		this.bookingDate = bookingDate;
	}
	public int getNoOfSeats() {
		return noOfSeats;
	}
	public void setNoOfSeats(int noOfSeats) {
		this.noOfSeats = noOfSeats;
	}
	public double getTotalAmt() {
		return totalAmt;
	}
	public void setTotalAmt(double totalAmt) {
		this.totalAmt = totalAmt;
	}
	public String getBookingStatus() {
		return bookingStatus;
	}
	public void setBookingStatus(String bookingStatus) {
		this.bookingStatus = bookingStatus;
	}
	public int getMemberId() {
		return memberId;
	}
	public void setMemberId(int memberId) {
		this.memberId = memberId;
	}
	public int getMovieId() {
		return movieId;
	}
	public void setMovieId(int movieId) {
		this.movieId = movieId;
	}
	public Booking( LocalDate bookingDate, int noOfSeats, double totalAmt, String bookingStatus,
			int memberId, int movieId) {
		super();
		this.bookingDate = bookingDate;
		this.noOfSeats = noOfSeats;
		this.totalAmt = totalAmt;
		this.bookingStatus = bookingStatus;
		this.memberId = memberId;
		this.movieId = movieId;
	}
	public Booking() {
		super();
	}
	@Override
	public String toString() {
		return "Booking [bookingId=" + bookingId + ", bookingDate=" + bookingDate + ", noOfSeats=" + noOfSeats
				+ ", totalAmt=" + totalAmt + ", bookingStatus=" + bookingStatus + ", memberId=" + memberId
				+ ", movieId=" + movieId + "]";
	}
	

}
