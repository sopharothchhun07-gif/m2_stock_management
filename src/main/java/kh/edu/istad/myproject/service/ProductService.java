
package kh.edu.istad.myproject.service;

import kh.edu.istad.myproject.dto.ProductResponse;

import java.util.List;

public interface ProductService {

    // Get all products
    List<ProductResponse> getAllProducts();

}
