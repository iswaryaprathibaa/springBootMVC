package com.hexaware.boot.mvc.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hexaware.boot.mvc.Entity.Customer;
import com.hexaware.boot.mvc.Repository.CustomerRepo;

@Service
public class CustomerService {

	@Autowired
	CustomerRepo repo;

	public Customer saveD(Customer c) {
		Customer r=repo.save(c);
		return r;
	}

	public List<Customer> addCustomers(List<Customer> list) {
		List<Customer> res=repo.saveAll(list);
		return res;
	}

	public List<Customer> showAllCustomers() {
		List<Customer> res=repo.findAll();
		return res;
	}

	public Customer findCustomer(int id) {
		Customer c=repo.findById(id).orElse(null);
		return c;
	}

	public String deleteCustomer(int id) {
		Customer c=repo.findById(id).orElse(null);
		if(c!=null)
		{
			repo.delete(c);
			return "Customer deleted";
		}
		return "No customer found";
	}

	public String withdraw(int id, double amount) {
		Customer c=repo.findById(id).orElse(null);
		if(c!=null && amount>0)
		{
			if(c.getBalance()>=amount) {
			
			c.setBalance(c.getBalance()-amount);
			repo.save(c);
			return "Amount Withdrawn";
		}
			else {
				return "Insufficient balance";
			}
		
	}
		return "No Account found";
	}

	public String deposit(int id, double amount) {
		Customer c=repo.findById(id).orElse(null);
		if(c!=null && amount>0)
		{
			c.setBalance(c.getBalance()+amount);
			repo.save(c);
			return "Amount deposited";
		}
		return "No customer found";
	}
	
}
