package com.ecom.app.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecom.app.dto.UserRequest;
import com.ecom.app.dto.UserResponse;
import com.ecom.app.services.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/users")
public class UserController {
	
    private final UserService userService;
	
	@GetMapping()
	public ResponseEntity<List<UserResponse>> getAllUsers()
	{
		return new ResponseEntity<>(userService.getAllUsers(), HttpStatus.OK);
	}
	
	@PostMapping()
	public ResponseEntity<String> addUser(@RequestBody UserRequest user)
	{		
		return ResponseEntity.ok(userService.addUser(user));
	}
	
	@GetMapping("/{id}")
	public  ResponseEntity<UserResponse> getUser(@PathVariable Long id)
	{
//		User user=userService.getUser(id).;
//		
//		if(user==null)
//		{
//			return ResponseEntity.notFound().build();
//		}
		return userService.getUser(id).map(ResponseEntity::ok).orElseGet(()->ResponseEntity.notFound().build());
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<String> updateUser(@PathVariable Long id, @RequestBody UserRequest user)
	{
		boolean updated = userService.updateUser(id, user);
		
		if(updated)
		{
			return ResponseEntity.ok("User Updated Successfully");
		}
		return ResponseEntity.notFound().build();
	}

}
