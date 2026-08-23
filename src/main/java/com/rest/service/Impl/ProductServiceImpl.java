package com.rest.service.Impl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContextException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.rest.dto.ProductDto;
import com.rest.entity.Product;
import com.rest.excep.AppException;
import com.rest.repo.ProductRepository;
import com.rest.request.AddProduct;
import com.rest.request.UpdateRequest;
import com.rest.service.ProductService;

@Service
public class ProductServiceImpl  implements ProductService{
	
	@Autowired
	private ProductRepository prepo;
	
	@Autowired
	private ModelMapper mapper;

	@Override
	public ProductDto addProduct(AddProduct request) {
		Product p=mapper.map(request, Product.class);
		p=prepo.save(p);
		ProductDto dto=mapper.map(p,ProductDto.class);
		return dto;
	}

	@Override
	public ProductDto getProductById(Integer productId) {
		Product p=prepo.findById(productId).orElse(null);
		if(p==null) {
			throw new AppException("Product not found!" , HttpStatus.NOT_FOUND);
		}
	return mapper.map(p, ProductDto.class);
	}

	@Override
	public List<ProductDto> getAllProducts() {
		List<Product> plist=prepo.findAll();
		if(plist==null && plist.isEmpty()) {
			throw new AppException("No Product Found!!", HttpStatus.NOT_FOUND);
		}
		
		List<ProductDto> pdtoList=plist.stream()
				.map((p)->mapper.map(p,ProductDto.class))
				.collect(Collectors.toList());
		return pdtoList;
	}

	@Override
	public ProductDto updateProduct(Integer productId, UpdateRequest request) {
		Product existingProduct=prepo.findById(productId)
				.orElseThrow(()->new AppException("Product not found!", HttpStatus.NOT_FOUND));
		mapper.map(request, existingProduct);
		Product afferUpdate=prepo.save(existingProduct);
		return mapper.map(afferUpdate, ProductDto.class);
	}

	@Override
	public void deleteProductById(Integer productId) {
		Product p=prepo.findById(productId).orElseThrow(()->new AppException("Product Not Found!", HttpStatus.NOT_FOUND));
		prepo.deleteById(productId);
		
	}

}
