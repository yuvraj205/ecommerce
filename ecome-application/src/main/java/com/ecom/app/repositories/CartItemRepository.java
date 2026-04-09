package com.ecom.app.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ecom.app.models.CartItem;
import com.ecom.app.models.Product;
import com.ecom.app.models.User;

@Repository
public interface CartItemRepository extends JpaRepository<CartItem, Long>{

	CartItem findByUserAndProduct(User user, Product product);

	void deleteByUserAndProduct(User user, Product product);

	List<CartItem> findByUser(User user);

	void deleteByUser(User user);

}
