package com.product.crud.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.product.crud.dto.ApiResponse;
import com.product.crud.dto.ProductDTO;
import com.product.crud.entity.Product;
import com.product.crud.service.ProductService;


@RestController
@RequestMapping("/product")
public class ProductController {
	

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

	@PostMapping("/save")
	public ResponseEntity<ApiResponse<Product>> createProduct(@RequestBody ProductDTO dto) {

		Product saveProduct = service.saveProduct(dto);

		ApiResponse<Product> response = new ApiResponse<>(false, saveProduct, "Product created successfully");

		return new ResponseEntity<>(response, HttpStatus.CREATED);
	}

	
   @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Product>> getProductById(@PathVariable Long id) {

       Product productById = service.getProductById(id);

       ApiResponse<Product> response = new ApiResponse<>(false, productById, "product fetched successfully");

       return new ResponseEntity<>(response, HttpStatus.OK);
  }
   
   
   @GetMapping("/all")
   public ResponseEntity<ApiResponse<List<Product>>> getAllProducts() {

       List<Product> allProducts = service.getAllProducts();

       ApiResponse<List<Product>> response =new ApiResponse<>(false, allProducts, "All products fetched successfully");

       return new ResponseEntity<>(response, HttpStatus.OK);
   }
   
   
   @DeleteMapping("/delete/{id}")
   public ResponseEntity<ApiResponse<String>> deleteProductById(@PathVariable Long id) {

       service.deleteProductById(id);

       ApiResponse<String> response = new ApiResponse<>(false, null, "product deleted successfully");

       return new ResponseEntity<>(response, HttpStatus.OK);
   }
   
   
   @PutMapping("/update/{id}")
   public ResponseEntity<ApiResponse<Product>> updateProduct(@PathVariable Long id, @RequestBody ProductDTO dto) {

       Product updatedProduct = service.updateProduct(id, dto);

       ApiResponse<Product> response =new ApiResponse<>(false, updatedProduct, "product updated successfully");

       return new ResponseEntity<>(response, HttpStatus.OK);
   }

}
