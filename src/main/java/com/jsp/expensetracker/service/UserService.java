package com.jsp.expensetracker.service;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;

import com.jsp.expensetracker.entity.User;
import com.jsp.expensetracker.entity.User;
@Service
public interface UserService {
	User registerUser(User user);

	User getUserByEmail(String email);
	


}
