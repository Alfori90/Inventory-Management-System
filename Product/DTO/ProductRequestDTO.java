package com.codeline.Product.DTO;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class ProductRequestDTO {
    @NotEmpty(message = "Product Name Must Not Be Empty")
    private String name;
    @Min(value = 1,message = "Price must be greater than zero ")
    private int price;
    @Positive(message = "Quantity must not be negative")
    private Integer availableQuantity;
    @NotEmpty(message = "Category is Required")
    private String category;

}
