package com.example.inventory;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/products")
public class ProductController {
    private List<Product> products = new ArrayList<>();

    @GetMapping
    public List<Product> getAll() {
        return products;
    }

    @PostMapping
    public Product add(@RequestBody Product p) {
        products.add(p);
        return p;
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id) {
        products.removeIf(p -> p.getId() == id);
    }
}
