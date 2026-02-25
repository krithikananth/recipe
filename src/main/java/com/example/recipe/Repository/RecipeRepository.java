package com.example.recipe.Repository;
import com.example.recipe.Model.RecipeEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface RecipeRepository extends
        JpaRepository<RecipeEntry, Long>,
        JpaSpecificationExecutor<RecipeEntry> {

    boolean existsByTitleAndCuisine(String title, String cuisine);
    boolean existsByDescription(String description);
}
