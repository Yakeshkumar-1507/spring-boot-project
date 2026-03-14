package org.scalesoft.productservice.controller;

import org.scalesoft.productservice.dto.ProductResponseDTO;
import org.scalesoft.productservice.model.Product;
import org.scalesoft.productservice.service.ProductService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    public ProductResponseDTO save(@RequestBody Product product) {
        return productService.create(product);
    }

    @GetMapping
    public List<Product> findAll() {
        return productService.findAll();
    }

}
