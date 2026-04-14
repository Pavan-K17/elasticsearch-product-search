package com.dse.controller;

import com.dse.model.Product;
import com.dse.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    // Insert
    @PostMapping
    public Product save(@RequestBody Product product) {
        return service.save(product);
    }

    // Basic search
    @GetMapping("/search")
    public List<Product> search(@RequestParam String keyword) {
        return service.search(keyword);
    }

    // Advanced search
    @GetMapping("/advanced-search")
    public List<Product> advancedSearch(
        @RequestParam(required = false) String keyword,
        @RequestParam(required = false) String category,
        @RequestParam(required = false) Double minPrice,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "5") int size,
        @RequestParam(defaultValue = "price") String sortBy) {

    return service.advancedSearch(keyword, category, minPrice, page, size, sortBy);
    }
}