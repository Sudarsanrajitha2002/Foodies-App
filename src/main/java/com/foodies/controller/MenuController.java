package com.foodies.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.*;

@RestController
@RequestMapping("/api/menu")
@CrossOrigin(origins = "*")
public class MenuController {

    @GetMapping
    public ResponseEntity<List<Map<String, Object>>> getMenu() {
        List<Map<String, Object>> menu = new ArrayList<>();
        
        Map<String, Object> item1 = new HashMap<>();
        item1.put("id", 1);
        item1.put("name", "Classic Burger");
        item1.put("price", 9.99);
        item1.put("category", "Main Course");
        menu.add(item1);
        
        Map<String, Object> item2 = new HashMap<>();
        item2.put("id", 2);
        item2.put("name", "Margherita Pizza");
        item2.put("price", 12.99);
        item2.put("category", "Main Course");
        menu.add(item2);
        
        Map<String, Object> item3 = new HashMap<>();
        item3.put("id", 3);
        item3.put("name", "Caesar Salad");
        item3.put("price", 7.99);
        item3.put("category", "Appetizer");
        menu.add(item3);
        
        return ResponseEntity.ok(menu);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getMenuItem(@PathVariable Long id) {
        Map<String, Object> item = new HashMap<>();
        item.put("id", id);
        item.put("name", "Item " + id);
        item.put("price", 9.99);
        return ResponseEntity.ok(item);
    }
    
    @PostMapping
    public ResponseEntity<String> addMenuItem(@RequestBody Map<String, Object> item) {
        return ResponseEntity.ok("Item added successfully");
    }
}
