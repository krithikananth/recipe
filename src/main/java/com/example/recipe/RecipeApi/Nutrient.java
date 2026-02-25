package com.example.recipe.RecipeApi;
import lombok.Data;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
@Data
public class Nutrient {

    private String calories;
    private String carbohydrateContent;
    private String cholesterolContent;
    private String fiberContent;
    private String proteinContent;
    private String saturatedFatContent;
    private String unsaturatedFatContent;
    private String sodiumContent;
    private String sugarContent;
    private String fatContent;
}