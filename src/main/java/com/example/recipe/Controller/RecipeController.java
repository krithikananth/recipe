package com.example.recipe.Controller;

import com.example.recipe.Model.RecipeEntry;
import com.example.recipe.Service.RecipeService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/recipes")
@RequiredArgsConstructor
public class RecipeController {

    private final RecipeService service;

    // 🔹 POST instead of GET
    @PostMapping("/load")
    public String loadData() {
        service.loadData();
        return "Data Loaded Successfully!";
    }

    @GetMapping("/all")
    public Page<RecipeEntry> getAll(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int limit) {

        return service.getAll(page, limit);
    }

    @GetMapping("/search")
    public Page<RecipeEntry> search(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String cuisine,
            @RequestParam(required = false) String rating,
            @RequestParam(required = false) String total_time,
            @RequestParam(required = false) String calories,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int limit) {

        return service.search(title, cuisine, rating, total_time, calories, page, limit);
    }
}