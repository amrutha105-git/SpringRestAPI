package com.rest.service;

import java.util.List;

import com.rest.dto.ProductDto;
import com.rest.request.AddProduct;
import com.rest.request.UpdateRequest;

public interface ProductService {
	
    ProductDto addProduct(AddProduct request);
	
	ProductDto getProductById(Integer productId);
	
	List<ProductDto> getAllProducts();
	
	ProductDto updateProduct(Integer productId, UpdateRequest request);
	
	void deleteProductById(Integer productId);

}
