package kh.edu.istad.myproject.service.impl;

import kh.edu.istad.myproject.dto.CategoryResponse;
import kh.edu.istad.myproject.dto.ProductResponse;
import kh.edu.istad.myproject.model.Products;
import kh.edu.istad.myproject.repository.ProductRepository;
import kh.edu.istad.myproject.service.ProductService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    @Override
    public List<ProductResponse> getAllProducts() {

        List<Products> products = productRepository.findAll();

        return products.stream().map(product -> {

            ProductResponse response = new ProductResponse();

            response.setId(product.getId());
            response.setName(product.getName());
            response.setUsername(product.getUsername());

            if (product.getCategory() != null) {
                CategoryResponse category = new CategoryResponse();

                category.setId(product.getCategory().getId());
                category.setName(product.getCategory().getName());

                response.setCategory(category);
            }

            return response;

        }).toList();
    }
}
