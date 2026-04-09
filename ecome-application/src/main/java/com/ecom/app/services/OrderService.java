package com.ecom.app.services;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.ecom.app.dto.OrderItemsDto;
import com.ecom.app.dto.OrderResponse;
import com.ecom.app.models.CartItem;
import com.ecom.app.models.Order;
import com.ecom.app.models.OrderItem;
import com.ecom.app.models.OrderStatus;
import com.ecom.app.models.User;
import com.ecom.app.repositories.OrderRepository;
import com.ecom.app.repositories.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderService 
{
	private final CartService cartService;
	private final UserRepository userRepository;
	private final OrderRepository orderRepository;
	
	public Optional<OrderResponse> createOrder(String userId) {
		
		List<CartItem> items = cartService.getCartByUser(userId);
		if(items.isEmpty())
		{
			return Optional.empty();
		}
		
		Optional<User> userOptioanl = userRepository.findById(Long.valueOf(userId));
		
		if(userOptioanl.isEmpty())
		{
			return Optional.empty();
		}
		User user = userOptioanl.get();
		
		BigDecimal totalPrice = items.stream().map(CartItem::getPrice).reduce(BigDecimal.ZERO, BigDecimal::add);
		
		
		Order order= new Order();
		order.setUser(user);
		order.setStatus(OrderStatus.CONFIRMED);
		order.setTotalAmount(totalPrice);
		
		List<OrderItem> orderItems = items.stream()
				.map(item-> new OrderItem(null, item.getProduct(), item.getQuantity(), item.getPrice(), order)).toList();
		
		order.setItems(orderItems);
		
		Order savedOrder =orderRepository.save(order);
		
		cartService.clearCart(userId);
		
		return Optional.of(mapToOrderResponse(savedOrder));
	}

	private OrderResponse mapToOrderResponse(Order order) {
		
      return new OrderResponse(order.getId(), 
    		                  order.getTotalAmount(),
    		                  order.getStatus(),
    		                  order.getItems().stream().map(item-> new OrderItemsDto(item.getId(), 
    		                		  item.getProduct().getId(), 
    		                		  item.getQuantity(), 
    		                		  item.getPrice(),item.getPrice().multiply(new BigDecimal(item.getQuantity())))).toList(),
    		                  order.getCreatedAt());
	}

}
