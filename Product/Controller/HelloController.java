package com.codeline.Product.Controller;


import com.codeline.Product.Services.ProductService;
import com.codeline.Product.entities.Product;
import com.codeline.Product.DTO.ProductRequestDTO;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController

public class HelloController {
    @Autowired
    ProductService productService;


@PostMapping("create")
public String createProduct(@Valid @RequestBody ProductRequestDTO request) {
    Product product = Product.builder()
            .name(request.getName())
            .category(request.getCategory())
            .price(request.getPrice())
            .availableQuantity(request.getAvailableQuantity())

            .build();
    productService.saveProduct(product);
    return "Added Product with ID: " + product.getId();
}
    @GetMapping("getAll")
    public List<Product> getAllProduct() {
        List<Product> productList = productService.getAllProducts();
        return productList;
    }

    @GetMapping("getById/{id}")
    public Product getProduct(@PathVariable int id) throws Exception {

        return productService.getProductById(id);
    }

    @PutMapping("update/{id}")
    public Product updateProduct(@PathVariable int id, @Valid @RequestBody ProductRequestDTO request) throws Exception {

        return productService.updateProduct(id,request);
    }


    @DeleteMapping("delete/{id}")
    public String deleteProduct(@PathVariable int id) throws Exception{
        productService.deleteProduct(id);
        return "SUCCESS";
    }
}
