package kh.edu.istad.myproject.mapper;

import kh.edu.istad.myproject.dto.CategoryResponse;
import kh.edu.istad.myproject.dto.ProductResponse;
import kh.edu.istad.myproject.model.Products;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    public ProductResponse toProductResponse(Products product) {

        ProductResponse response = new ProductResponse();

        response.setId(product.getId());
        response.setName(product.getName());
        response.setUsername(product.getUsername());

        if (product.getCategory() != null) {

            CategoryResponse categoryResponse = new CategoryResponse();

            categoryResponse.setId(product.getCategory().getId());
            categoryResponse.setName(product.getCategory().getName());

            response.setCategory(categoryResponse);
        }

        return response;
    }
}