package com.example.demo3456;

import com.example.demo3456.model.Category;
import com.example.demo3456.model.Product;
import com.example.demo3456.service.CategoryService;
import com.example.demo3456.service.ProductService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Demo3456Application {

	public static void main(String[] args) {
		SpringApplication.run(Demo3456Application.class, args);
	}

	@Bean
	public CommandLineRunner initData(ProductService productService, CategoryService categoryService) {
		return args -> {
			if (productService.getAll().isEmpty()) {
				Category laptop = categoryService.get(1);
				Category phone = categoryService.get(2);
				if (laptop != null && phone != null) {
					productService.add(new Product(0, "Laptop Dell XPS 15", 25000000, null, null, laptop));
					productService.add(new Product(0, "iPhone 15 Pro", 28000000, null, null, phone));
					productService.add(new Product(0, "Laptop Asus ROG", 32000000, null, null, laptop));
				}
			}
		};
	}
}
