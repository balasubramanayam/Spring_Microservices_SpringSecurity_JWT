package com.microservice.dao;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.microservice.model.User;

import jakarta.transaction.Transactional;

@Repository
@Transactional
public interface UserDao extends JpaRepository<User, Integer> {
       
	Optional<User> findByUsername(String username);

}
