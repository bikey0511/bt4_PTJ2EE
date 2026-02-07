package com.example.demo3456.service;

import com.example.demo3456.config.WebConfig;
import com.example.demo3456.model.Product;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class ProductService {
    private List<Product> listProduct = new ArrayList<>();
    
    public List<Product> getAll() {
        return listProduct;
    }

    public List<Product> searchByName(String keyword) {
        if (keyword == null || keyword.isBlank()) return listProduct;
        return listProduct.stream()
                .filter(p -> p.getName() != null && p.getName().toLowerCase().contains(keyword.toLowerCase().trim()))
                .toList();
    }
    
    public Product get(int id) {
        return listProduct.stream().filter(p -> p.getId() == id).findFirst().orElse(null);
    }
    
    public void add(Product newProduct) {
        int maxId = listProduct.stream().mapToInt(Product::getId).max().orElse(0);
        newProduct.setId(maxId + 1);
        listProduct.add(newProduct);
    }
    
    public void update(Product editProduct) {
        Product find = get(editProduct.getId());
        if(find != null) {
            find.setPrice(editProduct.getPrice());
            find.setName(editProduct.getName());
            if(editProduct.getImage() != null) {
                find.setImage(editProduct.getImage());
            }
        }
    }

    public void delete(int id) {
        listProduct.removeIf(p -> p.getId() == id);
    }
    
    public void updateImage(Product newProduct, MultipartFile imageProduct) {
        if (imageProduct == null || imageProduct.isEmpty()) return;
        String contentType = imageProduct.getContentType();
        if (contentType != null && contentType.startsWith("image/")) {
            try {
                Path pathFileUpload = WebConfig.UPLOAD_IMAGES_DIR;
                Files.createDirectories(pathFileUpload);
                String newFileName = UUID.randomUUID().toString() + "_" + imageProduct.getOriginalFilename();
                Files.copy(imageProduct.getInputStream(), pathFileUpload.resolve(newFileName));
                newProduct.setImage(newFileName);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
