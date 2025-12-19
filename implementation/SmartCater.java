package implementation;

import java.util.List;
import java.util.Scanner;

public class SmartCater {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== SmartCater Demo ===");
        System.out.println("Feature: View ingredients for a selected meal");
        System.out.println("Available meals:");

        List<Meal> meals = SampleData.createMeals();
        for (Meal meal : meals) {
            System.out.println(
                    meal.getId() + ") "
                            + meal.getName() + " - "
                            + meal.getCategory() + " - "
                            + meal.getPrice() + " €"
            );
        }

        System.out.println("Enter Meal-number or 0 if you want to exit:");
        int meal_id = scanner.nextInt();
        if (meal_id == 0) {
            System.out.println("Exit demo");
            return;
        }
        // Error-Handling
        if (meal_id > meals.size() || meal_id < 0) {
            System.out.println("Error: Meal does not exist.");
            return;
        }

        Meal selectedMeal = meals.get(meal_id - 1);     // -1 because the inizes starts with 0
        System.out.println("Ingredients for meal: " + selectedMeal.getName());
        for (String ingredient : selectedMeal.getIngredients().keySet()) {
            System.out.println(
                    ingredient + ": " + selectedMeal.getIngredients().get(ingredient)
            );
        }
    }
}
