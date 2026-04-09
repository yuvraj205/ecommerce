package com.ecom.app.services;

import java.util.List;
import java.util.Optional;

import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import com.ecom.app.dto.ProductRequest;
import com.ecom.app.dto.ProductResponse;
import com.ecom.app.models.Product;
import com.ecom.app.repositories.ProductRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductService {
	
	private final ProductRepository productRepository;

	public ProductResponse createProduct(ProductRequest productRequest) {
		
	     Product product = new Product();
	     
	     updateProductFromRequest(product,productRequest);
	     
	   Product savedProduct = productRepository.save(product);
		
		return mapToProductResponse(savedProduct);
	}

	private ProductResponse mapToProductResponse(Product savedProduct) {
		
		  ProductResponse response = new ProductResponse();
		  
		  response.setId(savedProduct.getId());
		  response.setActive(savedProduct.getActive());
		  response.setCategory(savedProduct.getCategory());
		  response.setDescription(savedProduct.getDescription());
		  response.setImageUrl(savedProduct.getImageUrl());
		  response.setName(savedProduct.getName());
		  response.setPrice(savedProduct.getPrice());
		  response.setStockQuantity(savedProduct.getStockQuantity());
		
		return response;
	}

	private void updateProductFromRequest(Product product, ProductRequest productRequest) {
		    product.setName(productRequest.getName());
		    product.setDescription(productRequest.getDescription());
		    product.setCategory(productRequest.getCategory());
		    product.setImageUrl(productRequest.getImageUrl());
		    product.setPrice(productRequest.getPrice());
		    product.setStockQuantity(productRequest.getStockQuantity());
		
	}

	public Optional<ProductResponse> updateProduct(Long id, ProductRequest productRequest) {
		
//		Product product  = productRepository.findById(id).get();
//		
//		updateProductFromRequest(product, productRequest);
//		
//		Product updatedProduct =  productRepository.save(product);
//		
//		return mapToProductResponse(updatedProduct);
		
		
	return  productRepository.findById(id).map(existingProduct -> {
			updateProductFromRequest(existingProduct, productRequest);
			Product updatedProduct =  productRepository.save(existingProduct);			
			return mapToProductResponse(updatedProduct);
		});
	}
	
	
	public List<ProductResponse> getAllProducts()
	{
		 return productRepository.findByActiveTrue().stream().map(this::mapToProductResponse).toList();
	}

	public boolean deleteProduct(Long id) {
		return productRepository.findById(id).map(product ->{
			product.setActive(false);
			productRepository.save(product);
			return true;
		}).orElse(false);
		
	}

	public List<ProductResponse> searchProducts(String keyword) {
		
	return productRepository.searchProducts(keyword).stream().map(this::mapToProductResponse).toList();
		

	}

}
