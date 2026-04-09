package com.ecom.app.controllers;

import java.util.List;

import org.apache.catalina.connector.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ecom.app.dto.ProductRequest;
import com.ecom.app.dto.ProductResponse;
import com.ecom.app.services.ProductService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/products")
public class ProductController {
	
	private final ProductService productService;
	
	@PostMapping
	public ResponseEntity<ProductResponse> createProduct(@RequestBody ProductRequest product)
	{
		return new ResponseEntity<>(productService.createProduct(product),HttpStatus.CREATED);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<ProductResponse> updateProduct(@PathVariable Long id ,@RequestBody ProductRequest product)
	{
		return productService.updateProduct(id, product).map(ResponseEntity::ok)
				.orElseGet(()-> ResponseEntity.notFound().build());
	}

	
	@GetMapping
	public ResponseEntity<List<ProductResponse>> getProducts()
	{
		return ResponseEntity.ok(productService.getAllProducts());
	}
	
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteProduct(@PathVariable Long id)
	{
		boolean deleted =  productService.deleteProduct(id);
		return deleted ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build() ;
	}
	
	
	@GetMapping("search")
	public ResponseEntity<List<ProductResponse>> searchProducts(@RequestParam String keyword)
	{

      return ResponseEntity.ok(productService.searchProducts(keyword));
	}
}
