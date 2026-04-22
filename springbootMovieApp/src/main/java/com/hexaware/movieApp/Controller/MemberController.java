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

import com.hexaware.movieApp.Entity.Member;
import com.hexaware.movieApp.Service.MemberService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/Member")
public class MemberController {
	@Autowired
	MemberService serv;
	
	@PostMapping("/add")
	public Member addMember(@Valid @RequestBody Member m)
	{
		Member r=serv.saveMember(m);
		return r;
	}
	@PostMapping("/addMembers")
	public List<Member> addMembers(@RequestBody List<@Valid Member> m)
	{
		List<Member> r=serv.saveMembers(m);
		return r;
	}
	@GetMapping("/showAll")
	public List<Member> showAll()
	{
		List<Member> l=serv.showAllMembers();
		return l;
	}
	@GetMapping("/search/{id}")
	public Member searchMember(@PathVariable int id)
	{
		Member m=serv.findMember(id);
		return m;
	}
	@DeleteMapping("/delete/{id}")
	public String deleteMember(@PathVariable int id)
	{
		return serv.deleteMem(id);
	}
	@PutMapping("/update/{id}")
	public String updateMember(@PathVariable int id,@Valid @RequestBody Member updatedmem)
	{
		return serv.updateMem(id,updatedmem);
	}
}
