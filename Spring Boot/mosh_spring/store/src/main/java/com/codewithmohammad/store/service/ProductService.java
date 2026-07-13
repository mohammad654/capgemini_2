package com.codewithmohammad.store.service;

import com.codewithmohammad.store.entities.Product;
import com.codewithmohammad.store.repositories.ProductsRepository;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.ExampleMatcher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProductService {
    private final ProductsRepository productsRepository;

    public ProductService(ProductsRepository productsRepository) {
        this.productsRepository = productsRepository;
    }

    @Transactional
    public void showProductsByPriceRange(Double minPrice, Double maxPrice) {
        System.out.println("===========================================================");
        var products = productsRepository.findProductsByPriceUsingProcedure(minPrice, maxPrice);
        products.forEach(product -> {
            System.out.println("Product: " + product.getName() + ", Price: " + product.getPrice());
            System.out.println("-------------------------------------------------------");
        }); 
        System.out.println("===========================================================");
    }

    // Query by Example - Search products by name (case-insensitive, contains)
    public void findProductsByNameExample(String name) {
        System.out.println("\n=========== Query by Example: Find by Name ===========");
        
        // Create a Product probe with the search criteria
        Product probe = new Product();
        probe.setName(name);
        
        // Create an ExampleMatcher for case-insensitive contains matching
        ExampleMatcher matcher = ExampleMatcher.matching()
                .withIgnoreCase()
                .withStringMatcher(ExampleMatcher.StringMatcher.CONTAINING);
        
        Example<Product> example = Example.of(probe, matcher);
        var products = productsRepository.findAll(example);
        
        products.forEach(product -> {
            System.out.println("Product: " + product.getName() + ", Price: " + product.getPrice() + ", Description: " + product.getDescription());
        });
        System.out.println("===========================================================");
    }

    // Query by Example - Search products by price range using probe
    public void findProductsByPriceExample(Double minPrice, Double maxPrice) {
        System.out.println("\n=========== Query by Example: Complex Search ===========");
        
        // Note: QBE doesn't support range queries directly
        // This example shows exact price matching
        Product probe = new Product();
        probe.setPrice(minPrice);
        
        Example<Product> example = Example.of(probe);
        var products = productsRepository.findAll(example);
        
        products.forEach(product -> {
            System.out.println("Product: " + product.getName() + ", Price: " + product.getPrice());
        });
        System.out.println("===========================================================");
    }

    // Query by Example - Find all Electronics products
    public void findProductsByCategoryExample(String categoryName) {
        System.out.println("\n=========== Query by Example: Find by Category ===========");
        
        Product probe = new Product();
        // Note: For nested properties, you need to set the entire object
        // This is a simplified example
        
        ExampleMatcher matcher = ExampleMatcher.matching()
                .withIgnoreNullValues();
        
        Example<Product> example = Example.of(probe, matcher);
        var products = productsRepository.findAll(example);
        
        products.forEach(product -> {
            System.out.println("Product: " + product.getName() + ", Category: " + 
                (product.getCategory() != null ? product.getCategory().getName() : "N/A"));
        });
        System.out.println("===========================================================");
    }

    // Query by Example - Demonstrate different matchers
    public void demonstrateQBEMatchers() {
        System.out.println("\n=========== Query by Example: Different Matchers ===========");
        
        Product probe = new Product();
        probe.setName("Laptop");
        
        // Exact matching (default)
        ExampleMatcher exactMatcher = ExampleMatcher.matching();
        Example<Product> exactExample = Example.of(probe, exactMatcher);
        
        System.out.println("Exact match:");
        productsRepository.findAll(exactExample).forEach(p -> 
            System.out.println("  - " + p.getName()));
        
        // Case-insensitive + contains
        ExampleMatcher containsMatcher = ExampleMatcher.matching()
                .withIgnoreCase()
                .withStringMatcher(ExampleMatcher.StringMatcher.CONTAINING);
        Example<Product> containsExample = Example.of(probe, containsMatcher);
        
        System.out.println("\nContains match (case-insensitive):");
        productsRepository.findAll(containsExample).forEach(p -> 
            System.out.println("  - " + p.getName()));
        
        // Starts with
        ExampleMatcher startsMatcher = ExampleMatcher.matching()
                .withStringMatcher(ExampleMatcher.StringMatcher.STARTING);
        Example<Product> startsExample = Example.of(probe, startsMatcher);
        
        System.out.println("\nStarts with match:");
        productsRepository.findAll(startsExample).forEach(p -> 
            System.out.println("  - " + p.getName()));
        
        System.out.println("===========================================================");
    }
}
