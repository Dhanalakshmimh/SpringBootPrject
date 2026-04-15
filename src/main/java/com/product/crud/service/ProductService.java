package com.product.crud.service;
import java.util.List;

import com.product.crud.dto.ProductDTO;
import com.product.crud.entity.Product;

public interface ProductService {
	
	public Product  saveProduct(ProductDTO dto);
	
	public Product getProductById(Long id);
	
	public List<Product> getAllProducts();
	
	public void deleteProductById(Long id);
	
	public Product updateProduct(Long id, ProductDTO dto);


}
