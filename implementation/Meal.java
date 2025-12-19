package implementation;

import java.util.Map;

enum Category {
    MEAT,
    VEGAN,
    VEGETARIAN,
    QUICK_MEAL,
    GLUTEN_FREE
}


public class Meal {
    private final int id;
    private final String name;
    private final double price;
    private final Map<String, Integer> ingredients;
    private final Category category;


    public Meal(int id, String name, double price, Map<String, Integer> ingredients, Category category) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.ingredients = ingredients;
        this.category = category;
    }


    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public Map<String, Integer> getIngredients() {
        return ingredients;
    }

    public Category getCategory() {
        return category;
    }
}
