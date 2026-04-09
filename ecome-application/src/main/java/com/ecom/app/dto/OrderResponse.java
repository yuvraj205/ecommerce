package com.ecom.app.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import com.ecom.app.models.OrderStatus;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderResponse {

	private Long id;
	private BigDecimal totalAmount;
	private OrderStatus status;
	private List<OrderItemsDto> items;
	private LocalDateTime createdAt;
}
