package com.example.recipe.Repository;
import com.example.recipe.Model.RecipeEntry;
import org.springframework.data.jpa.domain.Specification;
import jakarta.persistence.criteria.Expression;
import java.lang.*;
public class Specifications {

    public static Specification<RecipeEntry> compare(
            String field,
            Double value,
            String op) {

        return (root, query, cb) -> {
            if (value == null || op == null) return null;

            return switch (op) {
                case "<=" -> cb.le(root.get(field), value);
                case ">=" -> cb.ge(root.get(field), value);
                case "<"  -> cb.lt(root.get(field), value);
                case ">"  -> cb.gt(root.get(field), value);
                case "="  -> cb.equal(root.get(field), value);
                default -> null;
            };
        };
    }
    public static Specification<RecipeEntry> titleLike(String title) {
        return (root, query, cb) ->
                title == null ? null :
                        cb.like(cb.lower(root.get("title")),
                                "%" + title.toLowerCase() + "%");
    }
    public static Specification<RecipeEntry> cuisineEq(String cuisine) {
        return (root, query, cb) ->
                cuisine == null ? null :
                        cb.equal(root.get("cuisine"), cuisine);
    }

    public static Specification<RecipeEntry> ratingGte(Double rating) {
        return (root, query, cb) ->
                rating == null ? null :
                        cb.greaterThanOrEqualTo(root.get("rating"), rating);
    }

    public static Specification<RecipeEntry> totalTimeLte(Integer time) {
        return (root, query, cb) ->
                time == null ? null :
                        cb.lessThanOrEqualTo(root.get("totalTime"), time);
    }
    public static Specification<RecipeEntry> caloriesCompare(
            Integer calories, String op) {

        return (root, query, cb) -> {

            if (calories == null || op == null) return null;

            Expression<Integer> cal =
                    cb.function("CAST",
                            Integer.class,
                            cb.function("JSON_UNQUOTE",
                                    String.class,
                                    cb.function("JSON_EXTRACT",
                                            String.class,
                                            root.get("nutrients"),
                                            cb.literal("$.calories"))));

            return switch (op) {
                case "<=" -> cb.lessThanOrEqualTo(cal, calories);
                case ">=" -> cb.greaterThanOrEqualTo(cal, calories);
                case "="  -> cb.equal(cal, calories);
                case "<"  -> cb.lessThan(cal, calories);
                case ">"  -> cb.greaterThan(cal, calories);
                default -> null;
            };
        };
    }
}