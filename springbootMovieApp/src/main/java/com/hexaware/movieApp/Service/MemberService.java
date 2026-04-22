package com.hexaware.movieApp.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hexaware.movieApp.Entity.Member;
import com.hexaware.movieApp.Repository.MemberRepo;

@Service
public class MemberService {
	@Autowired
	MemberRepo repo;

	public Member saveMember(Member m) {
		Member res=repo.save(m);
		return res;
	}
	public List<Member> saveMembers(List<Member> m) {
		List<Member> res=repo.saveAll(m);
		return res;
	}

	public List<Member> showAllMembers() {
		List<Member> res=repo.findAll();
		if(res!=null) {
		return res;}
		return null;
	}

	public Member findMember(int id) {
		Member res=repo.findById(id).orElse(null);
		if(res!=null) {
		return res;}
		return null;
	}

	public String deleteMem(int id) {
		Member res=repo.findById(id).orElse(null);
		if(res!=null)
		{
			repo.delete(res);
			return "Member deleted";
		}
		return "No Member found";
	}

	public String updateMem(int id, Member updatedmem) {
		Member res=repo.findById(id).orElse(null);
		if(res!=null)
		{
			
			res.setName(updatedmem.getName());
			res.setEmail(updatedmem.getEmail());
			res.setMobileNo(updatedmem.getMobileNo());
			res.setCity(updatedmem.getCity());
			res.setPassword(updatedmem.getPassword());
			repo.save(res);
			return "Member updated";
		}
		return "No Member found";
	}
	
	
}
