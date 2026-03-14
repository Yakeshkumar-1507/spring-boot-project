package org.scalesoft.productservice.service;

import org.scalesoft.productservice.dto.ProductResponseDTO;
import org.scalesoft.productservice.model.Product;
import org.scalesoft.productservice.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    final private ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> findAll() {
        return productRepository.findAll();
    }

    public ProductResponseDTO create(Product product) {
        Product savedProduct = productRepository.save(product);
        return convertToDTO(savedProduct);
    }


    private ProductResponseDTO convertToDTO(Product product) {
        ProductResponseDTO productResponseDTO = new ProductResponseDTO();
        productResponseDTO.setName(product.getName());
        productResponseDTO.setDescription(product.getDescription());
        productResponseDTO.setPrice(product.getPrice());
        return productResponseDTO;
    }

}
