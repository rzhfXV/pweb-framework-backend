package com.projectweb.controller;

import com.projectweb.dto.ApiResponse;
import com.projectweb.entity.Product;
import com.projectweb.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping
    public ResponseEntity<ApiResponse> getAllProducts() {
        List<Product> products = productService.getAllProducts();
        return ResponseEntity.ok(new ApiResponse(true, "Success", products));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse> getProductById(@PathVariable Integer id) {
        Product product = productService.getProductById(id);
        if (product != null) {
            return ResponseEntity.ok(new ApiResponse(true, "Success", product));
        }
        return ResponseEntity.ok(new ApiResponse(false, "Product not found", null));
    }

    @PostMapping
    public ResponseEntity<ApiResponse> createProduct(@RequestBody Product product) {
        Product saved = productService.saveProduct(product);
        return ResponseEntity.ok(new ApiResponse(true, "Product created", saved));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse> updateProduct(@PathVariable Integer id, @RequestBody Product product) {
        Product existing = productService.getProductById(id);
        if (existing != null) {
            product.setId(id);
            Product updated = productService.saveProduct(product);
            return ResponseEntity.ok(new ApiResponse(true, "Product updated", updated));
        }
        return ResponseEntity.ok(new ApiResponse(false, "Product not found", null));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteProduct(@PathVariable Integer id) {
        productService.deleteProduct(id);
        return ResponseEntity.ok(new ApiResponse(true, "Product deleted", null));
    }
}
