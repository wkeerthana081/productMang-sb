
package com.example.demo.Controller;

import org.springframework.web.bind.annotation.*;

@RestController
public class ProductManagementController {

    @GetMapping("/products")
    public String getAllProducts() {
        return "Displaying all products";
    }

    @GetMapping("/products/{id}")
    public String getProduct(@PathVariable int id) {
        return "Product ID: " + id;
    }

    @PostMapping("/products")
    public String addProduct(@RequestBody String product) {
        return "Product added successfully: " + product;
    }

    @PutMapping("/products/{id}")
    public String updateProduct(@PathVariable int id,
                                @RequestBody String product) {
        return "Product " + id + " updated successfully: " + product;
    }

    @DeleteMapping("/products/{id}")
    public String deleteProduct(@PathVariable int id) {
        return "Product " + id + " deleted successfully";
    }
}
