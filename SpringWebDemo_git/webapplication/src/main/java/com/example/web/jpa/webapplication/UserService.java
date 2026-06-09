package com.example.web.jpa.webapplication;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
	
	 @Autowired 
	  private UserRepository  userRepository;

	    public Optional<User> getUserById(int id) {
	        return userRepository.findById(id);
	    }

	    public User saveUser(User user) {
	        return userRepository.save(user);
	    }

	    public Iterable<User> getAllUsers() {
	        return userRepository.findAll();
	    }


	    public void deleteUser(int id) {
	        userRepository.deleteById(id);
	    }
	
}
