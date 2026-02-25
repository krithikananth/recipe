package com.example.recipe.Service;

import com.example.recipe.Model.RecipeEntry;
import org.springframework.data.domain.Page;

public interface RecipeService {

    void loadData();

    Page<RecipeEntry> getAll(int page, int size);

    Page<RecipeEntry> search(
            String title,
            String cuisine,
            String rating,
            String totalTime,
            String calories,
            int page,
            int size);
}