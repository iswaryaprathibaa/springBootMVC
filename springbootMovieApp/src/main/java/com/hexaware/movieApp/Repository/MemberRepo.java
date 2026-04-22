package com.hexaware.movieApp.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hexaware.movieApp.Entity.Member;

public interface MemberRepo extends JpaRepository<Member,Integer>{

}
