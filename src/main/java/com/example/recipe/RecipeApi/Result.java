package com.example.recipe.RecipeApi;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;
@JsonIgnoreProperties(ignoreUnknown = true)
@Data
public class Result {

    private String cuisine;
    private String title;
    private Double rating;
    private Integer prep_time;
    private Integer cook_time;
    private Integer total_time;
    private String description;
    private String serves;
    private Nutrient nutrients;

    private String URL;   // add this
}