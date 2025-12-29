package com.excelr.ExcelrAugOauthDemo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.excelr.ExcelrAugOauthDemo.entity.User;

public interface UserRepository extends JpaRepository<User, Integer> {
	User findByUserName(String username);
}
