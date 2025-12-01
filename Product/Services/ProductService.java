package com.codeline.Product.Services;

import com.codeline.Product.DTO.ProductRequestDTO;
import com.codeline.Product.entities.Product;
import com.codeline.Product.repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
public class ProductService {
    @Autowired
    ProductRepository productRepository;

    public List<Product> getAllProducts() {
        List<Product> activeProducts = new ArrayList<>();
        for (Product product : productRepository.findAll()) {
            if (Boolean.TRUE.equals(product.getIsActive())) {
                activeProducts.add(product);
            }
        }
        return activeProducts;
    }

    public Product saveProduct(Product product) {
        product.setCreatedDate(new Date());
        product.setIsActive(Boolean.TRUE);
        return productRepository.save(product);
    }

    public Product updateProduct(int id, ProductRequestDTO request) throws Exception {
        Product product = getProductById(id);

        product.setName(request.getName());
        product.setCategory(request.getCategory());
        product.setPrice(request.getPrice());
        product.setAvailableQuantity(request.getAvailableQuantity());
        product.setUpdatedDate(new Date());

        return productRepository.save(product);
    }

    public void deleteProduct(Integer id) throws Exception {
        Product existingProduct = productRepository.findById(id).get();
        if (existingProduct != null && existingProduct.getIsActive()) {
            existingProduct.setUpdatedDate(new Date());
            existingProduct.setIsActive(Boolean.FALSE);
           productRepository.save(existingProduct);
        } else {
            throw new Exception("BAD REQUEST");
        }
    }

    public Product getProductById(Integer id) throws Exception {
        Product existingProduct = productRepository.findById(id).get();
        if (existingProduct != null && existingProduct.getIsActive()) {
            return existingProduct;
        } else {
            throw new Exception("BAD REQUEST");
        }
    }




}
