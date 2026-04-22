package com.hexaware.boot.mvc.Controller;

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

import com.hexaware.boot.mvc.Entity.Customer;
import com.hexaware.boot.mvc.Service.CustomerService;

@RestController
@RequestMapping("/Customer")
public class CustomerController {
	
	@Autowired
	CustomerService service;
	
	@PostMapping("/saveData")
	public Customer storeData(@RequestBody Customer c)
	{
		Customer r=service.saveD(c);
		return r;
	}
	@PostMapping("/saveCustomers")
	public List<Customer> storeCustomers(@RequestBody List<Customer> list)
	{
		List<Customer> listr=service.addCustomers(list);
		return listr;
	}
	@GetMapping("/showAll")
	public List<Customer> showAll()
	{
		List<Customer> list=service.showAllCustomers();
		return list;
	}
	@GetMapping("/search/{id}")
	public Customer searchCust(@PathVariable int id)
	{
		Customer c=service.findCustomer(id);
		return c;
	}
	@DeleteMapping("/delete/{id}")
	public String deleteCust(@PathVariable int id)
	{
		return service.deleteCustomer(id);
	}
	@PutMapping("/withdraw/{id}/{amount}")
	public String withdrawAmount(@PathVariable int id,@PathVariable double amount)
	{
		return service.withdraw(id,amount);
		
	}
	@PutMapping("/Deposit/{id}/{amount}")
	public String depositAmount(@PathVariable int id,@PathVariable double amount)
	{
		return service.deposit(id,amount);
	}
}
