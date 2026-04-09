package com.ecom.app.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.ecom.app.dto.AddressDto;
import com.ecom.app.dto.UserRequest;
import com.ecom.app.dto.UserResponse;
import com.ecom.app.models.Address;
import com.ecom.app.models.User;
import com.ecom.app.repositories.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {
	
    private final UserRepository userRepository;

	
	public List<UserResponse> getAllUsers()
	{
		return  userRepository.findAll().stream().map(user->mapToUserResponse(user)).toList();
	}
	
	public String addUser(UserRequest userRequest)
	{
		User user = new User();
		updateUserFromRequest(user,userRequest);
		
		userRepository.save(user);
		return "User add Successfully";
	}
	
	
	private void updateUserFromRequest(User user, UserRequest userRequest) {
		 user.setFirstName(userRequest.getFirstName());
		 user.setLastName(userRequest.getLastName());
		 user.setEmail(userRequest.getEmail());
		 user.setPhone(userRequest.getPhone());
		 if(userRequest.getAddress()!=null)
		 {
                 Address address = new Address();
                 
                 address.setState(userRequest.getAddress().getState());
                 address.setCity(userRequest.getAddress().getCity());
                 address.setStreet(userRequest.getAddress().getStreet());
                 address.setCountry(userRequest.getAddress().getCountry());
                 address.setZipcode(userRequest.getAddress().getZipcode());
                user.setAddress(address);
		 }
		
	}

	public Optional<UserResponse> getUser(Long id)
	{
		
		
//	   return userList.stream().filter(user->user.getId()==id).findFirst();
//		for(User user : userList)
//		{
//			if(user.getId()==id)
//			{
//				return user;
//			}
//		}
		
		return  userRepository.findById(id).map(this::mapToUserResponse);
	}
	
	public boolean updateUser(Long id, UserRequest UpdatedUser)
	{

		 return userRepository.findById(id).map(existingUser->{
			 updateUserFromRequest(existingUser, UpdatedUser);
			 userRepository.save(existingUser);
			 return true;
		 }).orElse(false);
		
		
	}
	
	private UserResponse mapToUserResponse(User user)
	{
		UserResponse response =new UserResponse();
		
		response.setId(String.valueOf(user.getId()));
		response.setFirstName(user.getFirstName());
		response.setLastName(user.getLastName());
		response.setEmail(user.getEmail());
		response.setPhone(user.getPhone());
		response.setRole(user.getRole());
		
		if(user.getAddress()!=null)
		{
			
			AddressDto addressDto = new AddressDto();
            addressDto.setState(user.getAddress().getState());
            addressDto.setCity(user.getAddress().getCity());
            addressDto.setCountry(user.getAddress().getCountry());
            addressDto.setStreet(user.getAddress().getStreet());
            addressDto.setZipcode(user.getAddress().getZipcode());
            
            response.setAddress(addressDto);
		}
		
		return response;
		
		
		
	}

}
