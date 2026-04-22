package com.hexaware.movieApp.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Entity
public class Member {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int memId;
	@NotBlank(message="Name shoud not be empty")
	private String name;
	@Email
	private String email;
	@Pattern(regexp="^[6-9][0-9]{9}$")
	private String mobileNo;
	@NotBlank(message="City should not be blank")
	private String city;
	@NotBlank(message="Password is required")
	@Size(min=8,message="Password is min 8 characters")
	private String password;
	public int getMemId() {
		return memId;
	}
	public void setMemId(int memId) {
		this.memId = memId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getMobileNo() {
		return mobileNo;
	}
	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public Member(String name, String email, String mobileNo, String city, String password) {
		super();
		this.name = name;
		this.email = email;
		this.mobileNo = mobileNo;
		this.city = city;
		this.password = password;
	}
	public Member() {
		super();
	}
	@Override
	public String toString() {
		return "Member [memId=" + memId + ", name=" + name + ", email=" + email + ", mobileNo=" + mobileNo + ", city="
				+ city + ", password=" + password + "]";
	}
	
}
