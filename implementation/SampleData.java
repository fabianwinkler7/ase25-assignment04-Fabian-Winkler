package implementation;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class SampleData {

    public static List<Meal> createMeals() {

        List<Meal> meals = new ArrayList<Meal>();
        meals.add(new Meal(
                1,
                "Vegan Chili",
                9,
                Map.of(
                        "Kidney beans", 2,
                        "Tomatoes", 1,
                        "Onion", 1,
                        "Bell pepper", 1,
                        "Chili powder (tsp)", 2
                ),
                Category.VEGAN
        ));

        meals.add(new Meal(
                2,
                "Pasta Primavera",
                11,
                Map.of(
                        "Pasta (g)", 250,
                        "Zucchini", 1,
                        "Cherry tomatoes (g)", 200,
                        "Garlic cloves", 2,
                        "Olive oil (tbsp)", 2
                ),
                Category.QUICK_MEAL
        ));

        meals.add(new Meal(
                3,
                "Grilled Chicken with Rice",
                13.99,
                Map.of(
                        "Chicken breast (g)", 300,
                        "Rice (g)", 200,
                        "Paprika", 1,
                        "Onion", 1
                ),
                Category.MEAT
        ));

        meals.add(new Meal(
                4,
                "Gluten-Free Pancakes",
                8.99,
                Map.of(
                        "Gluten-free flour (g)", 200,
                        "Milk (ml)", 300,
                        "Eggs", 2,
                        "Baking powder (tsp)", 2
                ),
                Category.GLUTEN_FREE
        ));

        return meals;
    }

}
