package com.zidio.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.zidio.entity.User;

public interface UserDataGetRepository  extends JpaRepository<User, Long>{

}
