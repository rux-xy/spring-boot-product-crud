package com.example.demo.service.impl;

import com.example.demo.dto.ProductDTO;
import com.example.demo.entity.Product;
import com.example.demo.repository.ProductRepository;
import com.example.demo.service.ProductService;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repo;

    public ProductServiceImpl(ProductRepository repo) {
        this.repo = repo;
    }

    private Product mapToEntity(ProductDTO dto) {
        Product p = new Product();
        p.setProductName(dto.getProductName());
        p.setCategory(dto.getCategory());
        p.setPrice(dto.getPrice());
        p.setQuantity(dto.getQuantity());
        return p;
    }

    private ProductDTO mapToDTO(Product p) {
        ProductDTO dto = new ProductDTO();
        dto.setProductName(p.getProductName());
        dto.setCategory(p.getCategory());
        dto.setPrice(p.getPrice());
        dto.setQuantity(p.getQuantity());
        return dto;
    }

    @Override
    public ProductDTO addProduct(ProductDTO productDTO) {
        Product saved = repo.save(mapToEntity(productDTO));
        return mapToDTO(saved);
    }

    @Override
    public List<ProductDTO> getAllProducts() {
        return repo.findAll().stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public List<ProductDTO> searchProducts(String name) {
        Product p = repo.findByProductNameIgnoreCase(name);
        return p == null ? List.of() : List.of(mapToDTO(p));
    }

    @Override
    public String deleteProductByName(String name) {
        Product p = repo.findByProductNameIgnoreCase(name);
        if (p == null) return "Product not found";
        repo.delete(p);
        return "Deleted successfully";
    }
}
