package com.hexaware.boot.mvc.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hexaware.boot.mvc.Entity.Customer;

public interface CustomerRepo extends JpaRepository<Customer,Integer> {

}
