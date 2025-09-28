package com.zidio.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import com.zidio.entity.User;
import com.zidio.repository.UserDataGetRepository;
import org.springframework.stereotype.Service;

@Service
public class UserDataGetService {

	@Autowired
	private UserDataGetRepository userDataGetRepository;
	
	public UserDataGetService(UserDataGetRepository userDataGetRepository) {
        this.userDataGetRepository = userDataGetRepository;
    }

    public List<User> getAllUsers() {
        return userDataGetRepository.findAll();
    }
}
