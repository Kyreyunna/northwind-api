package com.pluralsight.northwindapi.controller;

import com.pluralsight.northwindapi.model.Product;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Optional;

public class OrderController {
//    @GetMapping("/{id}")
//    public ResponseEntity<Product> getProductById(@PathVariable int id) {
//        Optional<Product> product = productService.getProductById(id);
//
//        if (product.isPresent()) {
//            return ResponseEntity.ok(product.get());
//        }
//
//        return ResponseEntity.notFound().build();
//    }
}
