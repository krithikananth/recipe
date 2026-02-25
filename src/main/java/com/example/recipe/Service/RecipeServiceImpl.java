package com.example.recipe.Service;

import com.example.recipe.Model.RecipeEntry;
import com.example.recipe.Repository.RecipeRepository;
import com.example.recipe.Repository.Specifications;
import com.example.recipe.RecipeApi.Result;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.ClassPathResource;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import java.util.List;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class RecipeServiceImpl implements RecipeService {

    private final RecipeRepository repo;

    @Override
    public void loadData() {
        try {

            ObjectMapper mapper = new ObjectMapper();

            InputStream is =
                    new ClassPathResource("Data/US_recipes_null.json")
                            .getInputStream();

            Map<String, Result> data =
                    mapper.readValue(is,
                            new TypeReference<Map<String, Result>>() {});

            List<RecipeEntry> batch = new ArrayList<>();
            int batchSize = 1500;
            int count = 0;

            for (Result r : data.values()) {

                RecipeEntry entry = RecipeEntry.builder()
                        .title(r.getTitle())
                        .cuisine(r.getCuisine())

                        .rating(r.getRating())
                        .prepTime(r.getPrep_time())
                        .cookTime(r.getCook_time())
                        .totalTime(r.getTotal_time())
                        .description(r.getDescription())
                        .serves(r.getServes())
                        .nutrients(mapper.writeValueAsString(r.getNutrients()))
                        .build();

                batch.add(entry);
                count++;

                if (batch.size() == batchSize) {
                    repo.saveAll(batch);
                    repo.flush();
                    batch.clear();
                    System.out.println("Saved " + count);
                }
            }

            if (!batch.isEmpty()) {
                repo.saveAll(batch);
                repo.flush();
            }

            System.out.println("TOTAL SAVED = " + count);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public Page<RecipeEntry> getAll(int page, int size) {
        Pageable pageable =
                PageRequest.of(page - 1, size,
                        Sort.by("rating").descending());
        return repo.findAll(pageable);
    }

    @Override
    public Page<RecipeEntry> search(
            String title,
            String cuisine,
            String ratingStr,
            String totalTimeStr,
            String caloriesStr,
            int page,
            int size) {

        Pageable pageable = PageRequest.of(page - 1, size);
        Specification<RecipeEntry> spec = (root, query, cb) -> null;

        if (title != null)
            spec = spec.and(Specifications.titleLike(title));

        if (cuisine != null)
            spec = spec.and(Specifications.cuisineEq(cuisine));

        // ⭐ RATING
        if (ratingStr != null) {
            Double rating = getNumber(ratingStr);
            String op = getOperator(ratingStr);
            spec = spec.and(Specifications.compare("rating", rating, op));
        }

        // ⭐ TOTAL TIME
        if (totalTimeStr != null) {
            Double time = getNumber(totalTimeStr);
            String op = getOperator(totalTimeStr);
            spec = spec.and(Specifications.compare("totalTime", time, op));
        }

        // ⭐ CALORIES  ← ADD HERE
        if (caloriesStr != null) {
            Integer cal = getNumber(caloriesStr).intValue();
            String op = getOperator(caloriesStr);
            spec = spec.and(Specifications.caloriesCompare(cal, op));
        }

        return repo.findAll(spec, pageable);
    }
    private Double getNumber(String input) {
        if (input == null) return null;
        return Double.valueOf(input.replaceAll("[^0-9.]", ""));
    }

    private String getOperator(String input) {
        if (input == null) return null;
        if (input.startsWith(">=")) return ">=";
        if (input.startsWith("<=")) return "<=";
        if (input.startsWith(">")) return ">";
        if (input.startsWith("<")) return "<";
        if (input.startsWith("=")) return "=";
        return "=";
    }
}