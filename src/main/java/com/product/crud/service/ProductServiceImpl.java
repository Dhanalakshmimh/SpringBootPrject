package com.product.crud.service;

import java.util.List;

import org.springframework.stereotype.Service;


import com.product.crud.dto.ProductDTO;
import com.product.crud.entity.Product;
import com.product.crud.exception.ResourceNotFoundException;
import com.product.crud.repository.ProductRepository;

@Service
public class ProductServiceImpl implements ProductService {

//	public static ProductServiceImpl instance;
//
//	private final ProductRepository repo = null;
//
//	private ProductServiceImpl(ProductRepository repo) {
//		this.repo = repo;
//	}
//
//	public static ProductServiceImpl getInstance(ProductRepository repo) {
//		if (instance == null) {
//			instance = new ProductServiceImpl(repo);
//		}
//		return instance;
//		
//	}
	
   
	
	private final ProductRepository repo;
	
		public ProductServiceImpl(ProductRepository repo) {
			this.repo = repo;
		}

		@Override
		public Product saveProduct(ProductDTO dto) {

		    Product product = new Product();

		    product.setPname(dto.getPname());
		    product.setPdec(dto.getPdec());
		    product.setPimg(dto.getPimg());

		    return repo.save(product);
		}

		@Override
		public Product getProductById(Long id) {

			return repo.findById(id).orElseThrow(() -> new RuntimeException("Product not found by id: " + id));
		}
		
		
		@Override
		public List<Product> getAllProducts() {
			
			return repo.findAll();
		}

		@Override
		public void deleteProductById(Long id) {

			Product product = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product not found by id: " + id));

			repo.deleteById(id);
		}
		
		@Override
		public Product updateProduct(Long id, ProductDTO dto) {

		    Product product = repo.findById(id)
		            .orElseThrow(() -> new ResourceNotFoundException("Product not found by id: " + id));

		    product.setPname(dto.getPname());
		    product.setPdec(dto.getPdec());
		    product.setPimg(dto.getPimg());

		    return repo.save(product);
		}

}
		