package com.example.recipe.Model;

import jakarta.persistence.*;
import lombok.*;

@Data
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RecipeEntry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String cuisine;
    private String title;
    private Double rating;

    private Integer prepTime;
    private Integer cookTime;
    private Integer totalTime;
    @Lob
    @Column(length = 5000)
    private String description;

    private String serves;
    @Column(columnDefinition = "JSON")
    private String nutrients;   // store JSON string

}