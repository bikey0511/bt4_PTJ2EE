package com.example.demo3456.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Max;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.web.multipart.MultipartFile;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
public class Product {
    private int id;
    
    @NotBlank(message = "Tên sản phẩm không được để trống")
    private String name;
    
    @Min(value = 1, message = "Giá sản phẩm không được nhỏ hơn 1")
    @Max(value = 99999999, message = "Giá sản phẩm không được lớn hơn 99999999")
    private int price;
    
    private String image;
    
    private MultipartFile imageProduct;
    
    private Category category;
}
