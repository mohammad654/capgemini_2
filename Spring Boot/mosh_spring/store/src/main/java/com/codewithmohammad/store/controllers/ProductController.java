package com.codewithmohammad.store.controllers;

import com.codewithmohammad.store.entities.Product;
import com.codewithmohammad.store.repositories.ProductsRepository;
import com.codewithmohammad.store.service.ProductService;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.ExampleMatcher;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    
    private final ProductsRepository productsRepository;
    private final ProductService productService;
    
    public ProductController(ProductsRepository productsRepository, ProductService productService) {
        this.productsRepository = productsRepository;
        this.productService = productService;
    }
    
    // GET all products
    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        List<Product> products = (List<Product>) productsRepository.findAll();
        return ResponseEntity.ok(products);
    }
    
    // GET product by ID
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        Optional<Product> product = productsRepository.findById(id);
        return product.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    // POST - Create new product
    @PostMapping
    public ResponseEntity<Product> createProduct(@RequestBody Product product) {
        Product savedProduct = productsRepository.save(product);
        return ResponseEntity.ok(savedProduct);
    }
    
    // PUT - Update product
    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable Long id, @RequestBody Product product) {
        if (!productsRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        product.setId(id);
        Product updatedProduct = productsRepository.save(product);
        return ResponseEntity.ok(updatedProduct);
    }
    
    // DELETE product
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        if (!productsRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        productsRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
    
    // GET products by price range using stored procedure
    @GetMapping("/by-price")
    public ResponseEntity<List<Product>> getProductsByPriceRange(
            @RequestParam Double minPrice, 
            @RequestParam Double maxPrice) {
        List<Product> products = productsRepository.findProductsByPriceUsingProcedure(minPrice, maxPrice);
        return ResponseEntity.ok(products);
    }
    
    // POST - Search products using Query by Example
    @PostMapping("/search")
    public ResponseEntity<List<Product>> searchProducts(@RequestBody Product probe) {
        ExampleMatcher matcher = ExampleMatcher.matching()
                .withIgnoreCase()
                .withStringMatcher(ExampleMatcher.StringMatcher.CONTAINING)
                .withIgnoreNullValues();
        
        Example<Product> example = Example.of(probe, matcher);
        List<Product> products = (List<Product>) productsRepository.findAll(example);
        return ResponseEntity.ok(products);
    }
}
