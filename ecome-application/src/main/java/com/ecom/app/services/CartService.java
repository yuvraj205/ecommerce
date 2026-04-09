package com.ecom.app.services;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.ecom.app.dto.CartItemRequest;
import com.ecom.app.models.CartItem;
import com.ecom.app.models.Product;
import com.ecom.app.models.User;
import com.ecom.app.repositories.CartItemRepository;
import com.ecom.app.repositories.ProductRepository;
import com.ecom.app.repositories.UserRepository;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
@Transactional
public class CartService {

	private final CartItemRepository catRepository;
	private final ProductRepository productRepository;
	private final UserRepository userRepository;
	
	public boolean addToCart(String userId, CartItemRequest request) {
		  
		Optional<Product> productOpt = productRepository.findById(request.getProductId());
		
		if(productOpt.isEmpty())
           return false;
		
		Product product = productOpt.get();
		
		
		if(product.getStockQuantity()<request.getQuantity())
			return false;
		
		
		Optional<User> userOpt = userRepository.findById(Long.valueOf(userId));
		
		if(userOpt.isEmpty())
			return false;
		
		User user= userOpt.get();
		
		CartItem existingCartItem = catRepository.findByUserAndProduct(user,product);
		
		if(existingCartItem!= null)
		{
			existingCartItem.setQuantity(existingCartItem.getQuantity()+request.getQuantity());
			existingCartItem.setPrice(product.getPrice().multiply(BigDecimal.valueOf(existingCartItem.getQuantity())));
			catRepository.save(existingCartItem);
		}
		
		else
		{
			CartItem cartItem = new CartItem();
			
			cartItem.setUser(user);
			cartItem.setProduct(product);
			cartItem.setQuantity(request.getQuantity());
			cartItem.setPrice(product.getPrice().multiply(BigDecimal.valueOf(request.getQuantity())));
			
			catRepository.save(cartItem);
			
		}
		return true;
	}

	public boolean deleteItemFromCart(String userId, Long productId) {
		
		Optional<User> userOpt = userRepository.findById(Long.valueOf(userId));
	
		Optional<Product> productOpt = productRepository.findById(productId);
		
		if(userOpt.isPresent() && productOpt.isPresent())
		{
			catRepository.deleteByUserAndProduct(userOpt.get(), productOpt.get());
			return true;
		}
		
		return false;
	}
	
	public List<CartItem> getCartByUser(String userId)
	{
		return userRepository.findById(Long.valueOf(userId)).map(catRepository::findByUser).orElseGet(List::of);

	}

	public void clearCart(String userId) {
		
		userRepository.findById(Long.valueOf(userId))
		.ifPresent(catRepository::deleteByUser);
		
	}

}
