package com.example.demo3456.controller;

import com.example.demo3456.model.Category;
import com.example.demo3456.model.Product;
import com.example.demo3456.service.CategoryService;
import com.example.demo3456.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequestMapping("/products")
public class ProductController {
    @Autowired
    private ProductService productService;
    @Autowired
    private CategoryService categoryService;
    
    @GetMapping("")
    public String Index(@RequestParam(required = false) String search, Model model) {
        model.addAttribute("listproduct", productService.searchByName(search));
        model.addAttribute("searchKeyword", search != null ? search : "");
        return "product/products";
    }
    
    @GetMapping("/create")
    public String Create(Model model) {
        Product product = new Product();
        product.setCategory(new Category());
        model.addAttribute("product", product);
        model.addAttribute("categories", categoryService.getAll());
        model.addAttribute("searchKeyword", "");
        return "product/create";
    }
    
    @PostMapping("/create")
    public String Create(@Valid Product newProduct, BindingResult result, @RequestParam("imageProduct") MultipartFile imageProduct, Model model) {
        if(result.hasErrors()) {
            model.addAttribute("product", newProduct);
            model.addAttribute("categories", categoryService.getAll());
            model.addAttribute("searchKeyword", "");
            return "product/create";
        }
        productService.updateImage(newProduct, imageProduct);
        if (newProduct.getCategory() != null && newProduct.getCategory().getId() != null) {
            newProduct.setCategory(categoryService.get(newProduct.getCategory().getId()));
        }
        productService.add(newProduct);
        return "redirect:/products";
    }
    
    @GetMapping("/edit/{id}")
    public String Edit(@PathVariable int id, Model model) {
        Product editProduct = productService.get(id);
        if(editProduct == null) {
            return "error/404"; // Trang lỗi
        }
        model.addAttribute("product", editProduct);
        model.addAttribute("categories", categoryService.getAll());
        model.addAttribute("searchKeyword", "");
        return "product/edit";
    }
    
    @PostMapping("/edit")
    public String Edit(@Valid Product editProduct, BindingResult result, @RequestParam("imageProduct") MultipartFile imageProduct, Model model) {
        if(result.hasErrors()) {
            model.addAttribute("product", editProduct);
            model.addAttribute("categories", categoryService.getAll());
            model.addAttribute("searchKeyword", "");
            return "product/edit";
        }
        productService.updateImage(editProduct, imageProduct);
        productService.update(editProduct);
        return "redirect:/products";
    }

    @PostMapping("/delete/{id}")
    public String Delete(@PathVariable int id) {
        productService.delete(id);
        return "redirect:/products";
    }
}
